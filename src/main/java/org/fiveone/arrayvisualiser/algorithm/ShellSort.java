package org.fiveone.arrayvisualiser.algorithm;

public class ShellSort extends Algorithm {
    private int i, j;
    private int gap;

    @Override
    public void init(int[] array) {
        this.array = array;
        done = array.length <= 1;
        i = j = gap = array.length / 2;
    }

    @Override
    public int[] step() {
        if (done) {
            return array;
        }
        
        if (j >= gap && array[j] < array[j - gap]) {
            swap(j, j - gap);
            j -= gap;
        }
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
