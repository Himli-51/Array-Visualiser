package org.fiveone.arrayvisualiser.algorithm;

public class Reverse extends Algorithm {
    private int i;

    @Override
    public void init(int[] array) {
        this.array = array;
        done = array.length <= 1;
        i = 0;
        highlights.clear();
    }

    @Override
    public int[] step() {
        highlights.clear();

        if (done) {
            return array;
        }

        swap(i, array.length - 1 - i);
        i++;
        done = i >= array.length / 2;

        return array;
    }

    @Override
    public String getName() { return "Reverse"; }
}
