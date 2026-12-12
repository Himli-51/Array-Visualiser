package org.fiveone.arrayvisualiser.algorithm;

import java.util.ArrayDeque;

public class MergeSort extends Algorithm {
    private class Frame {
        private final int left;
        private final int mid;
        private final int right;
        private int phase;
        private int[] leftArr;
        private int[] rightArr;
        private int i, j, k;

        private Frame(int left, int right) {
            this.left = left;
            this.right = right;
            mid = left + (right - left) / 2;
        }

        private void init() {
            leftArr = new int[mid - left + 1];
            rightArr = new int[right - mid];

            for (int i = 0; i < leftArr.length; i++) {
                leftArr[i] = array[left + i];
            }
            for (int i = 0; i < rightArr.length; i++) {
                rightArr[i] = array[mid + 1 + i];
            }

            i = j = 0;
            k = left;
        }
    }

    private ArrayDeque<Frame> stack;

    @Override
    public void init(int[] array) {
        this.array = array;
        stack = new ArrayDeque<>();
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
        if (frame.phase == 0) {
            frame.phase = 1;
            if (frame.left < frame.right) {
                stack.push(new Frame(frame.left, frame.mid));
            } else {
                stack.pop();
                done = stack.isEmpty();
            }
            return array;
        }

        if (frame.phase == 1) {
            frame.phase = 2;
            stack.push(new Frame(frame.mid + 1, frame.right));
            return array;
        }

        if (frame.phase == 2) {
            frame.init();
            frame.phase = 3;
            return array;
        }

        if (frame.i < frame.leftArr.length
                && (frame.j >= frame.rightArr.length
                    || frame.leftArr[frame.i] <= frame.rightArr[frame.j])) {
            array[frame.k++] = frame.leftArr[frame.i++];
        } else {
            array[frame.k++] = frame.rightArr[frame.j++];
        }

        if (frame.k > frame.right) {
            stack.pop();
            done = stack.isEmpty();
        }

        return array;
    }

    @Override
    public String getName() {
        return "Merge Sort";
    }
}
