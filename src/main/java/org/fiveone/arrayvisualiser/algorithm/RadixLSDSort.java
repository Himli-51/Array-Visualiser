package org.fiveone.arrayvisualiser.algorithm;

import java.util.Arrays;

public class RadixLSDSort extends Algorithm {
    private int defaultBase;

    private int max, exp;
    private int[] count, output;
    private int i;
    private byte state; // 0: counting, 1: outputting
    private int base;

    public RadixLSDSort(int defaultBase) {
        if (defaultBase < 2) {
            throw new IllegalArgumentException("Base must be greater than or equal to 2");
        }
        this.defaultBase = defaultBase;
    }

    public RadixLSDSort() {
        this(4);
    }

    @Override
    public void init(int[] array) {
        init(array, defaultBase);
    }

    public void init(int[] array, int base) {
        if (base < 2) {
            throw new IllegalArgumentException("Base must be greater than or equal to 2");
        }

        this.array = array;
        done = array.length <= 1;
        highlights.clear();
        max = Arrays.stream(array).max().orElse(0);
        exp = 1;
        count = new int[base];
        output = new int[array.length];
        i = 0;
        state = 0;
        this.base = base;
    }

    @Override
    public int[] step() {
        highlights.clear();

        if (done) {
            return array;
        }

        if (state == 0) {
            if (i < array.length) {
                count[(read(i) / exp) % base]++;
                i++;

                if (i >= array.length) {
                    for (int j = 1; j < base; j++) {
                        count[j] += count[j - 1];
                    }

                    for (int j = array.length - 1; j >= 0; j--) {
                        output[count[(array[j] / exp) % base] - 1] = array[j];
                        count[(array[j] / exp) % base]--;
                    }

                    i = 0;
                    state = 1;
                }
            }
        } else {
            if (i < array.length) {
                write(i, output[i]);
                i++;
                if (i >= array.length) {
                    exp *= base;
                    if (max / exp <= 0) {
                        done = true;
                    } else {
                        Arrays.fill(count, 0);
                        i = 0;
                        state = 0;
                    }
                }
            }
        }

        return array;
    }

    @Override
    public String getName() {
        return "Radix Sort (Least Significant Digit)";
    }
}
