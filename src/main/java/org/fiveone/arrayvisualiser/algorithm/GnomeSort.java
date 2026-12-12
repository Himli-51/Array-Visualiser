package org.fiveone.arrayvisualiser.algorithm;

public class GnomeSort extends Algorithm {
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

        if (array[i] >  array[i + 1]) {
            swap(i, i + 1);
            i += (i > 0) ? -1 : 1;
        } else {
            // visualiser.elementColors[i] = new Color(255, 60, 0);
            // visualiser.elementColors[i + 1] = new Color(255, 60, 0);
            i++;
        }
        done = i >= array.length - 1;

        return array;
    }

    @Override
    public String getName() { return "Gnome Sort"; }
}
