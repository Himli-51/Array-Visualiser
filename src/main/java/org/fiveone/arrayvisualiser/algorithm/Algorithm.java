package org.fiveone.arrayvisualiser.algorithm;

import org.fiveone.arrayvisualiser.model.AlgorithmFrame;
import org.fiveone.arrayvisualiser.model.AlgorithmFrame.HighlightRole;

import java.util.HashMap;
import java.util.Map;

public abstract class Algorithm {
    protected int[] array;
    protected boolean done;
    protected final Map<Integer, HighlightRole> highlights = new HashMap<>();

    public boolean isDone() {
        return done;
    }

    // Utility methods
    protected void swap(int id1, int id2) {
        int tmp = array[id1];
        write(id1, array[id2]);
        write(id2, tmp);
    }

    protected boolean more(int id1, int id2) {
        return read(id1) > read(id2);
    }

    protected boolean less(int id1, int id2) {
        return read(id1) < read(id2);
    }

    protected void write(int id, int value) {
        highlights.put(id, HighlightRole.WRITE);
        array[id] = value;
    }

    protected int read(int id) {
        highlights.put(id, HighlightRole.READ);
        return array[id];
    }

    public AlgorithmFrame stepFrame() {
        return new AlgorithmFrame(step(), getHighlights());
    }

    public Map<Integer, AlgorithmFrame.HighlightRole> getHighlights() {
        return Map.copyOf(highlights);
    }

    public abstract void init(int[] array);
    public abstract int[] step();
    public abstract String getName();
}
