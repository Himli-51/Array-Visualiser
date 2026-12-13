package org.fiveone.arrayvisualiser.algorithm;

import org.fiveone.arrayvisualiser.model.AlgorithmFrame.HighlightRole;

public class BubbleSort extends Algorithm {
    private int i;
    private int endIndex;
    private int newEndIndex;

    @Override
    public void init(int[] array) {
        this.array = array.clone();
        done = array.length <= 1;
        i = 0;
        endIndex = array.length - 1;
        newEndIndex = 0;
        highlights.clear();
    }

    @Override
    public int[] step() {
        highlights.clear();

        if (done) {
            return array;
        }

        if (more(i, i + 1)) {
            swap(i, i + 1);
            newEndIndex = i;
        }
        if (endIndex < array.length - 1) {
            highlights.put(endIndex + 1, HighlightRole.DONE);
        }

        i++;
        if (i >= endIndex) {
            endIndex = newEndIndex;
            newEndIndex = 0;
            i = 0;
            done = endIndex <= 0;
        }

        return array;
    }

    @Override
    public String getName() {
        return "Bubble Sort";
    }
}
