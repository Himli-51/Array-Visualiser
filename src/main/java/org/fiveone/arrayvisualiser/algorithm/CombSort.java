package org.fiveone.arrayvisualiser.algorithm;

public class CombSort extends Algorithm {
    private int i;
    private int gap;
    private boolean sorted;

    @Override
    public void init(int[] array) {
        this.array = array;
        done = array.length <= 1;
        i = 0;
        gap = (int)(array.length / 1.3f);
        sorted = false;
        highlights.clear();
    }

    @Override
    public int[] step() {
        highlights.clear();

        if (done) {
            return array;
        }

        if (more(i, i + gap)) {
            swap(i, i + gap);
            sorted = false;
        }
        i++;
        if (i + gap >= array.length) {
            if (sorted) {
                done = true;
                return array;
            }

            gap = (int)(gap / 1.3f);
            if (gap <= 1) {
                gap = 1;
                sorted = true;
            } else if (gap == 9 || gap == 10) {
                gap = 11;
            }
            i = 0;
        }

        return array;
    }

    @Override
    public String getName() { return "Comb Sort"; }
}
