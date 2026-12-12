package org.fiveone.arrayvisualiser.algorithm;

public class Check extends Algorithm {
    private int i;

    @Override
    public void init(int[] array) {
        this.array = array;
        done = array.length <= 1;
        i = 0;
    }

    @Override
    public int[] step() {
        if (done) {
            return array;
        }

        if (array[i] > array[i + 1]) {
            done = true;
            System.out.println("Array is not sorted!");
            return array;
        }
        i++;

        if (i >= array.length - 1) {
            done = true;
            System.out.println("Array is sorted!");
        }

        return array;
    }

    @Override
    public String getName() { return "Check"; }
}
