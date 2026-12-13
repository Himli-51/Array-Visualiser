package org.fiveone.arrayvisualiser.algorithm;

import org.fiveone.arrayvisualiser.model.AlgorithmFrame.HighlightRole;

public class Check extends Algorithm {
    public boolean verified;
    private int i;

    @Override
    public void init(int[] array) {
        this.array = array;
        done = array.length <= 1;
        verified = false;
        i = 0;
        highlights.clear();
    }

    @Override
    public int[] step() {
        if (done) {
            highlights.clear();
            return array;
        }

        if (more(i, i + 1)) {
            done = true;
            return array;
        }
        if (i > 0) {
            highlights.put(i - 1, HighlightRole.DONE);
        }
        i++;

        if (i >= array.length - 1) {
            highlights.put(i - 1, HighlightRole.DONE);
            highlights.put(i, HighlightRole.DONE);
            verified = done = true;
        }

        return array;
    }

    @Override
    public String getName() {
        return "Check";
    }
}
