package org.fiveone.arrayvisualiser.algorithm;

import org.fiveone.arrayvisualiser.model.AlgorithmFrame.HighlightRole;

public class ShellSort extends Algorithm {
    private int i, j;
    private int gap;

    @Override
    public void init(int[] array) {
        this.array = array;
        done = array.length <= 1;
        i = j = gap = array.length / 2;
        highlights.clear();
    }

    @Override
    public int[] step() {
        highlights.clear();

        if (done) {
            return array;
        }
        
        if (j >= gap) {
            if (less(j, j - gap)) {
                swap(j, j - gap);
                j -= gap;
            }
        }
        highlights.put(i, HighlightRole.DONE);
        if (j < gap || array[j] >= array[j - gap]) {
            i++;
            j = i;
            if (i >= array.length) {
                gap /= 2;
                i = j = gap;
                done = gap <= 0;
            }
        }

        return array;
    }

    @Override
    public String getName() { return "Shell Sort"; }
}
