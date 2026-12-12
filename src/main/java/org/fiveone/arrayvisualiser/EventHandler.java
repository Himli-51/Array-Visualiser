package org.fiveone.arrayvisualiser;

import org.fiveone.arrayvisualiser.algorithm.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class EventHandler implements ActionListener {
    private static final int ARRAY_LENGTH = 128;
    private int[] array;
    private String sortName;

    private Visualiser visualiser;

    private ArrayList<Algorithm> algorithms;
    private Shuffle shuffle;
    private Check check;
    private byte sortIndex;
    private byte state; // 0 = idle, 1 = shuffling, 2 = sorting, 3 = checking

    public EventHandler(Visualiser visualiser) {
        this.visualiser = visualiser;
        shuffle = new Shuffle();
        check = new Check();
        algorithms = new ArrayList<Algorithm>(20);
        algorithms.add(new MergeSort());
        algorithms.add(new HeapSort());
        algorithms.add(new QuickSort());
        algorithms.add(new RadixLSDSort(4));
        algorithms.add(new ShellSort());
        algorithms.add(new InsertionSort());
        algorithms.add(new CombSort());
        algorithms.add(new CocktailShakerSort());
        algorithms.add(new BubbleSort());
        algorithms.add(new SelectionSort());
        algorithms.add(new GnomeSort());

        sortIndex = 0;
        state = 0;

        array = createArray(ARRAY_LENGTH);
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
                shuffle.init(array);
                sortName = "Shuffling";
                break;
            case 1:
                shuffle.step();
                if (shuffle.isDone()) {
                    state = 2;
                    algorithms.get(sortIndex).init(array);
                    sortName = algorithms.get(sortIndex).getName();
                }
                break;
            case 2:
                algorithms.get(sortIndex).step();
                if (algorithms.get(sortIndex).isDone()) {
                    state = 3;
                    check.init(array);
                    sortName = "Checking";
                }
                break;
            case 3:
                check.step();
                if (check.isDone()) {
                    state = 0;
                    sortIndex++;
                    sortIndex %= algorithms.size();
                    sortName = "Idle";
                }
        }

        visualiser.update(array, sortName);
    }
    
}
