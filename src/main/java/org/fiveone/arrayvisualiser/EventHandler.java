package org.fiveone.arrayvisualiser;

import org.fiveone.arrayvisualiser.algorithm.*;
import org.fiveone.arrayvisualiser.model.AlgorithmFrame;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Map;

public class EventHandler implements ActionListener {
    private static final int ARRAY_LENGTH = 128;
    public static final int EVENT_INTERVAL_MS = 16;
    private static final int PHASE_DELAY_MS = 500;
    private static final int CYCLE_DELAY_MS = 1000;

    private AlgorithmFrame frame;
    private String sortName;

    private Visualiser visualiser;

    private final ArrayList<Algorithm> algorithms = new ArrayList<Algorithm>(20);
    private final ArrayList<Double> algorithmRates = new ArrayList<Double>(20);
    private final Shuffle shuffle = new Shuffle();
    private final Check check = new Check();
    private byte sortIndex = 0;
    private byte state; // 0 = idle, 1 = shuffling, 2 = sorting, 3 = checking
    private int delayTicks;
    private double stepAccumulator;
    private int stepTotal;
    private long algorithmStartNanos;
    private boolean algorithmTimerStarted;

    public EventHandler(Visualiser visualiser) {
        this.visualiser = visualiser;
        addAlgorithm(new QuickSort(), 0.8502);
        addAlgorithm(new MergeSort(), 1.4336);
        addAlgorithm(new HeapSort(), 0.7794);
        addAlgorithm(new RadixLSDSort(4), 0.8192);
        addAlgorithm(new ShellSort(), 0.9192);
        addAlgorithm(new InsertionSort(), 3.4680);
        addAlgorithm(new CombSort(), 1.3946);
        addAlgorithm(new CocktailShakerSort(), 4.4266);
        addAlgorithm(new OddEvenSort(), 6.1214);
        addAlgorithm(new BubbleSort(), 6.3262);
        addAlgorithm(new SelectionSort(), 6.6040);
        addAlgorithm(new GnomeSort(), 6.7048);

        state = 0;

        frame = new AlgorithmFrame(createArray(ARRAY_LENGTH), Map.of());
    }

    private void addAlgorithm(Algorithm algorithm, double rate) {
        if (!Double.isFinite(rate) || rate <= 0) {
            throw new IllegalArgumentException("Algorithm rate must be a positive finite number");
        }
        algorithms.add(algorithm);
        algorithmRates.add(rate);
    }

    private int[] createArray(int length) {
        int[] newArray = new int[length];
        for (int i = 0; i < length; i++) {
            newArray[i] = i + 1;
        }
        return newArray;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (delayTicks > 0) {
            delayTicks--;
            return;
        }

        switch (state) {
            case 0:
                state = 1;
                shuffle.init(frame.values());
                frame = frame.withoutHighlights();
                delay(CYCLE_DELAY_MS);
                break;
            case 1:
                stepTotal = 0;
                sortName = "Shuffling";
                frame = shuffle.stepFrame();
                if (shuffle.isDone()) {
                    state = 2;
                    frame = shuffle.stepFrame();
                    algorithms.get(sortIndex).init(frame.values());
                    stepAccumulator = 0;
                    algorithmTimerStarted = false;
                    delay(PHASE_DELAY_MS);
                }
                break;
            case 2:
                Algorithm algorithm = algorithms.get(sortIndex);
                if (!algorithmTimerStarted) {
                    algorithmStartNanos = System.nanoTime();
                    algorithmTimerStarted = true;
                }
                sortName = algorithm.getName();
                stepAccumulator += algorithmRates.get(sortIndex);
                while (stepAccumulator >= 1 && !algorithm.isDone()) {
                    frame = algorithm.stepFrame();
                    stepTotal++;
                    stepAccumulator--;
                }
                if (algorithm.isDone()) {
                    state = 3;
                    long elapsedNanos = System.nanoTime() - algorithmStartNanos;
                    System.out.printf("%s took %.3f ms (%s steps)%n",
                            algorithm.getName(), elapsedNanos / 1_000_000.0, stepTotal);
                    algorithmTimerStarted = false;
                    frame = algorithm.stepFrame();
                    check.init(frame.values());
                    stepAccumulator = 0;
                }
                break;
            case 3:
                sortName = "Checking";
                frame = check.stepFrame();
                if (check.isDone()) {
                    state = 0;
                    frame = check.stepFrame();
                    sortIndex++;
                    sortIndex %= algorithms.size();
                    sortName = "Done";
                }
        }

        visualiser.update(frame, sortName, stepTotal);
    }

    private void delay(int milliseconds) {
        delayTicks = (milliseconds + EVENT_INTERVAL_MS - 1) / EVENT_INTERVAL_MS;
    }
    
}
