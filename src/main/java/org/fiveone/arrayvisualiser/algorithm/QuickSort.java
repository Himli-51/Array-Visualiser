package org.fiveone.arrayvisualiser.algorithm;

import java.util.ArrayDeque;

public class QuickSort extends Algorithm {
    private class Frame {
        private int low, high;
        private int pivot;
        private int i, j;

        private Frame(int low, int high) {
            this.low = low;
            this.high = high;

            i = low - 1;
            j = low;
        }
    }

    private ArrayDeque<Frame> stack;

    @Override
    public void init(int[] array) {
        this.array = array;
        stack = new ArrayDeque<Frame>();
        done = array.length <= 1;
        highlights.clear();
        if (!done) {
            stack.push(new Frame(0, array.length - 1));
        }
    }

    @Override
    public int[] step() {
        highlights.clear();

        if (done) {
            return array;
        }

        Frame frame = stack.peek();

        if (frame.j < frame.high) {
            if (less(frame.j, frame.high)) {
                frame.i++;
                swap(frame.i, frame.j);
            }
            frame.j++;
        } else {
            swap(frame.i + 1, frame.high);
            frame.pivot = frame.i + 1;
            stack.pop();
            if (frame.pivot + 1 <= frame.high) {
                stack.push(new Frame(frame.pivot + 1, frame.high));
            }
            if (frame.low <= frame.pivot - 1) {
                stack.push(new Frame(frame.low, frame.pivot - 1));
            }
            done = stack.isEmpty();
        }

        return array;
    }

    @Override
    public String getName() {
        return  "Quick Sort";
    }
}
