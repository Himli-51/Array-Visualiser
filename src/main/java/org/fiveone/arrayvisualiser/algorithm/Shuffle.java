package org.fiveone.arrayvisualiser.algorithm;

import java.util.Random;

public class Shuffle extends Algorithm {
    private Random random;
    private int i;

    public Shuffle() {
        random = new Random();
    }

    @Override
    public void init(int[] array) {
        this.array = array;
        done = array.length <= 1;
        i = array.length - 1;
        highlights.clear();
    }

    @Override
    public int[] step() {
        if (done) {
            highlights.clear();
            return array;
        }

        highlights.clear();
        swap(i, random.nextInt(i + 1));
        i--;
        done = i <= 0;

        return array;
    }

    @Override
    public String getName() {
        return "Shuffle";
    }
}
