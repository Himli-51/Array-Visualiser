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
    private final Shuffle shuffle = new Shuffle();
    private final Check check = new Check();
    private byte sortIndex = 0;
    private byte state; // 0 = idle, 1 = shuffling, 2 = sorting, 3 = checking
    private int delayTicks;

    public EventHandler(Visualiser visualiser) {
        this.visualiser = visualiser;
        algorithms.add(new QuickSort());
        algorithms.add(new MergeSort());
        algorithms.add(new HeapSort());
        algorithms.add(new RadixLSDSort(4));
        algorithms.add(new ShellSort());
        algorithms.add(new InsertionSort());
        algorithms.add(new CombSort());
        algorithms.add(new CocktailShakerSort());
        algorithms.add(new BubbleSort());
        algorithms.add(new SelectionSort());
        algorithms.add(new GnomeSort());

        state = 0;

        frame = new AlgorithmFrame(createArray(ARRAY_LENGTH), Map.of());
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
                sortName = "Shuffling";
                frame = shuffle.stepFrame();
                if (shuffle.isDone()) {
                    state = 2;
                    frame = shuffle.stepFrame();
                    algorithms.get(sortIndex).init(frame.values());
                    delay(PHASE_DELAY_MS);
                }
                break;
            case 2:
                sortName = algorithms.get(sortIndex).getName();
                frame = algorithms.get(sortIndex).stepFrame();
                if (algorithms.get(sortIndex).isDone()) {
                    state = 3;
                    frame = algorithms.get(sortIndex).stepFrame();
                    check.init(frame.values());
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

        visualiser.update(frame, sortName);
    }

    private void delay(int milliseconds) {
        delayTicks = (milliseconds + EVENT_INTERVAL_MS - 1) / EVENT_INTERVAL_MS;
    }
    
}
