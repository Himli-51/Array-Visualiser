package org.fiveone.arrayvisualiser.algorithm;

import org.fiveone.arrayvisualiser.model.AlgorithmFrame.HighlightRole;

public class InsertionSort extends Algorithm {
    private int i, j;

    @Override
    public void init(int[] array) {
        this.array = array;
        done = array.length <= 1;
        i = j = 1;
        highlights.clear();
    }

    @Override
    public int[] step() {
        highlights.clear();

        if (done) {
            return array;
        }

        if (j > 0) {
            if (less(j, j - 1)) {
                swap(j, j - 1);
                j--;
            }
        }
        highlights.put(i, HighlightRole.DONE);
        if (j <= 0 || array[j] >= array[j - 1]) {
            i++;
            j = i;
            done = i >= array.length;
        }

        return array;
    }

    @Override
    public String getName() { return "Insertion Sort"; }
}
