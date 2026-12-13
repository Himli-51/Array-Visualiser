package org.fiveone.arrayvisualiser.algorithm;

import org.fiveone.arrayvisualiser.model.AlgorithmFrame.HighlightRole;

public class SelectionSort extends Algorithm {
    private int i, j;
    private int smallest;

    @Override
    public void init(int[] array) {
        this.array = array;
        done = array.length <= 1;
        i = j = 0;
        smallest = 0;
    }

    @Override
    public int[] step() {
        highlights.clear();

        if (done) {
            return array;
        }

        if (less(j, smallest)) {
            smallest = j;
        }
        j++;
        if (i > 0) {
            highlights.put(i - 1, HighlightRole.DONE);
        }
        if (j >= array.length) {
            swap(smallest, i);
            i++;
            j = i;
            smallest = i;
            done = i >= array.length - 1;
        }

        return array;
    }

    @Override
    public String getName() { return "Selection Sort"; }
}
