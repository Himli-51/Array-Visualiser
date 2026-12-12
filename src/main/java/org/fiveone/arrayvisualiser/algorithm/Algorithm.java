package org.fiveone.arrayvisualiser.algorithm;

public abstract class Algorithm {
    protected int[] array;
    protected boolean done;

    public boolean isDone() {
        return done;
    }

    // Utility methods
    protected void swap(int id1, int id2) {
        int tmp = array[id1];
        array[id1] = array[id2];
        array[id2] = tmp;
    }

    public abstract void init(int[] array);
    public abstract int[] step();
    public abstract String getName();
}
