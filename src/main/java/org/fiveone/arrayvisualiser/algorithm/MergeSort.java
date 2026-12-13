package org.fiveone.arrayvisualiser.algorithm;

import org.fiveone.arrayvisualiser.model.AlgorithmFrame.HighlightRole;

import java.util.ArrayDeque;

public class MergeSort extends Algorithm {
    private class Frame {
        private final int left;
        private final int mid;
        private final int right;
        private int phase;
        private int i, j, k, copy;

        private Frame(int left, int right) {
            this.left = left;
            this.right = right;
            mid = left + (right - left) / 2;
        }

        private void init() {
            i = left;
            j = mid + 1;
            k = left;
        }
    }

    private ArrayDeque<Frame> stack;
    private int[] auxiliary;

    @Override
    public void init(int[] array) {
        this.array = array;
        auxiliary = new int[array.length];
        stack = new ArrayDeque<>();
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
        if (frame.phase == 0) {
            frame.phase = 1;
            if (frame.left < frame.right) {
                stack.push(new Frame(frame.left, frame.mid));
            } else {
                stack.pop();
                done = stack.isEmpty();
            }
            return step();
        }

        if (frame.phase == 1) {
            frame.phase = 2;
            stack.push(new Frame(frame.mid + 1, frame.right));
            return step();
        }

        if (frame.phase == 2) {
            frame.init();
            frame.phase = 3;
        }

        if (frame.phase == 3) {
            if (frame.i <= frame.mid
                    && (frame.j > frame.right || array[frame.i] <= array[frame.j])) {
                if (frame.j <= frame.right) {
                    highlights.put(frame.j, HighlightRole.READ);
                }
                auxiliary[frame.k++] = read(frame.i++);
            } else {
                if (frame.i <= frame.mid) {
                    highlights.put(frame.i, HighlightRole.READ);
                }
                auxiliary[frame.k++] = read(frame.j++);
            }

            if (frame.k > frame.right) {
                frame.phase = 4;
                frame.copy = frame.left;
            }
            return array;
        }

        write(frame.copy, auxiliary[frame.copy]);
        frame.copy++;

        if (frame.copy > frame.right) {
            stack.pop();
            done = stack.isEmpty();
        } else {
            return array;
        }

        return array;
    }

    @Override
    public String getName() {
        return "Merge Sort";
    }
}
