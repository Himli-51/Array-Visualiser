package org.fiveone.arrayvisualiser;

import org.fiveone.arrayvisualiser.algorithm.*;
import org.fiveone.arrayvisualiser.model.AlgorithmFrame;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Map;

public class EventHandler implements ActionListener {
    private static final int ARRAY_LENGTH = 128;
    private AlgorithmFrame frame;
    private String sortName;

    private Visualiser visualiser;

    private final ArrayList<Algorithm> algorithms = new ArrayList<Algorithm>(20);
    private final Shuffle shuffle = new Shuffle();
    private final Check check = new Check();
    private byte sortIndex = 0;
    private byte state; // 0 = idle, 1 = shuffling, 2 = sorting, 3 = checking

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
        switch (state) {
            case 0:
                state = 1;
                shuffle.init(frame.values());
                frame = frame.withoutHighlights();
                sortName = "Shuffling";
                break;
            case 1:
                frame = shuffle.stepFrame();
                if (shuffle.isDone()) {
                    state = 2;
                    algorithms.get(sortIndex).init(frame.values());
                    sortName = algorithms.get(sortIndex).getName();
                }
                break;
            case 2:
                frame = algorithms.get(sortIndex).stepFrame();
                if (algorithms.get(sortIndex).isDone()) {
                    state = 3;
                    check.init(frame.values());
                    sortName = "Checking";
                }
                break;
            case 3:
                frame = check.stepFrame();
                if (check.isDone()) {
                    state = 0;
                    sortIndex++;
                    sortIndex %= algorithms.size();
                    sortName = "Idle";
                }
        }

        visualiser.update(frame, sortName);
    }
    
}
