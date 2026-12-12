package org.fiveone.arrayvisualiser.algorithm;

public class BubbleSort extends Algorithm {
    private int i;
    private int endIndex;
    private int newEndIndex;

    @Override
    public void init(int[] array) {
        this.array = array;
        done = array.length <= 1;
        i = 0;
        endIndex = array.length - 1;
        newEndIndex = 0;
    }

    @Override
    public int[] step() {
        if (done) {
            return array;
        }

        if (array[i] > array[i + 1]) {
            swap(i, i + 1);
            newEndIndex = i;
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
    public String getName() { return "Bubble Sort"; }
}
