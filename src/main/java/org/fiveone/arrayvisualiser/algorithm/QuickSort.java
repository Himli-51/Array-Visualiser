package org.fiveone.arrayvisualiser.algorithm;

import java.util.ArrayDeque;

public class QuickSort extends Algorithm {
    private class Frame {
        private int low, high;
        private int pivot;
        private int pivotIdx;
        private int i, j;

        private Frame(int low, int high) {
            this.low = low;
            this.high = high;

            pivot = array[high];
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
        if (!done) {
            stack.push(new Frame(0, array.length - 1));
        }
    }

    @Override
    public int[] step() {
        if (done) {
            return array;
        }

        Frame frame = stack.peek();

        if (frame.j < frame.high) {
            if (array[frame.j] < frame.pivot) {
                frame.i++;
                swap(frame.i, frame.j);
            }
            frame.j++;
        } else {
            swap(frame.i + 1, frame.high);
            frame.pivotIdx = frame.i + 1;
            stack.pop();
            if (frame.pivotIdx + 1 <= frame.high) {
                stack.push(new Frame(frame.pivotIdx + 1, frame.high));
            }
            if (frame.low <= frame.pivotIdx - 1) {
                stack.push(new Frame(frame.low, frame.pivotIdx - 1));
            }
            done = stack.isEmpty();
        }

        return array;
    }

    @Override
    public String getName() { return  "Quick Sort"; }
}
