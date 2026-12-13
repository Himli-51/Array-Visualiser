package org.fiveone.arrayvisualiser.algorithm;

public class HeapSort extends Algorithm {
    private enum Phase {
        BUILD,
        EXTRACT,
        SIFT
    }

    private Phase phase;
    private int heapSize;
    private int buildIndex;
    private int siftRoot;

    @Override
    public void init(int[] array) {
        this.array = array;
        heapSize = array.length;
        buildIndex = heapSize / 2 - 1;
        done = heapSize <= 1;
        highlights.clear();
        if (!done) {
            if (buildIndex >= 0) {
                phase = Phase.BUILD;
                siftRoot = buildIndex;
            } else {
                phase = Phase.EXTRACT;
            }
        }
    }

    @Override
    public int[] step() {
        highlights.clear();

        if (done) {
            return array;
        }

        if (phase == Phase.EXTRACT) {
            swap(0, heapSize - 1);
            heapSize--;
            if (heapSize <= 1) {
                done = true;
            } else {
                siftRoot = 0;
                phase = Phase.SIFT;
            }
            return array;
        }

        int largest = siftRoot;
        int left = 2 * siftRoot + 1;
        int right = left + 1;

        if (left < heapSize && more(left, largest)) {
            largest = left;
        }
        if (right < heapSize && more(right, largest)) {
            largest = right;
        }

        if (largest != siftRoot) {
            swap(siftRoot, largest);
            siftRoot = largest;
        } else if (phase == Phase.BUILD) {
            buildIndex--;
            if (buildIndex < 0) {
                phase = Phase.EXTRACT;
            } else {
                siftRoot = buildIndex;
            }
        } else {
            phase = Phase.EXTRACT;
        }

        return array;
    }

    @Override
    public String getName() {
        return "Heap Sort";
    }
}
