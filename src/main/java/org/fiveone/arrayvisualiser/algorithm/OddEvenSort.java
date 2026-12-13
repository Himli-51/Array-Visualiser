package org.fiveone.arrayvisualiser.algorithm;

public class OddEvenSort extends Algorithm {
    private int state;
    private boolean sorted;

    @Override
    public void init(int[] array) {
        this.array = array.clone();
        done = array.length <= 1;
        state = 1;
        sorted = true;
        highlights.clear();
    }

    @Override
    public int[] step() {
        if (done) {
            return array;
        }

        for (int i = state; i < array.length - 1; i += 2) {
            if (more(i, i + 1)) {
                swap(i, i + 1);
                sorted = false;
            }
        }
        state ^= 1;
        if (state == 1) {
            done = sorted;
            sorted = true;
        }

        highlights.clear();
        return array;
    }

    @Override
    public String getName() {
        return "Odd-Even Sort";
    }
    
}
