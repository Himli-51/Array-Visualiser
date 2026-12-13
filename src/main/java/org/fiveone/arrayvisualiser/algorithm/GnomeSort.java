package org.fiveone.arrayvisualiser.algorithm;

public class GnomeSort extends Algorithm {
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

        if (more(i, i + 1)) {
            swap(i, i + 1);
            i += (i > 0) ? -1 : 1;
        } else {
            i++;
        }
        done = i >= array.length - 1;

        return array;
    }

    @Override
    public String getName() { return "Gnome Sort"; }
}
