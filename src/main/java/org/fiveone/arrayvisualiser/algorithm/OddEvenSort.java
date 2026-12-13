package org.fiveone.arrayvisualiser.algorithm;

public class OddEvenSort extends Algorithm {
    private int i;
    private int state;
    private boolean sorted;

    @Override
    public void init(int[] array) {
        this.array = array.clone();
        done = array.length <= 1;
        i = 1;
        state = 1;
        sorted = true;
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
            sorted = false;
        }
        i += 2;
        if (i >= array.length - 1) {
            state ^= 1;
            i = state;
            if (state == 1) {
                done = sorted;
                sorted = true;
            }
        }

        return array;
    }

    @Override
    public String getName() {
        return "Odd-Even Sort";
    }
    
}
