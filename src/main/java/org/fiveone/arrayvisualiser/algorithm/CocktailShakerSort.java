package org.fiveone.arrayvisualiser.algorithm;

import org.fiveone.arrayvisualiser.model.AlgorithmFrame.HighlightRole;

public class CocktailShakerSort extends Algorithm {
    private int i;
    private int beginIndex, endIndex;
    private int newBeginIndex, newEndIndex;
    private int direction; // 1 = forward, -1 = backward

    @Override
    public void init(int[] array) {
        this.array = array;
        done = array.length <= 1;
        i = 0;
        beginIndex = 0;
        endIndex = array.length - 1;
        newBeginIndex = endIndex;
        newEndIndex = beginIndex;
        direction = 1; // Start by moving forward
        highlights.clear();
    }

    @Override
    public int[] step() {
        highlights.clear();

        if (done) {
            return array;
        }

        if (direction == 1) {
            if (more(i, i + 1)) {
                swap(i, i + 1);
                newEndIndex = i;
            }
            if (beginIndex > 0) {
                highlights.put(beginIndex - 1, HighlightRole.DONE);
            }
            if (endIndex < array.length - 1) {
                highlights.put(endIndex + 1, HighlightRole.DONE);
            }
            i++;
            if (i >= endIndex) {
                endIndex = newEndIndex;
                newEndIndex = beginIndex;
                direction = -1; // Change direction to backward
                i = endIndex;
                done = beginIndex >= endIndex;
            }
        } else {
            if (less(i, i - 1)) {
                swap(i, i - 1);
                newBeginIndex = i;
            }
            if (beginIndex > 0) {
                highlights.put(beginIndex - 1, HighlightRole.DONE);
            }
            if (endIndex < array.length - 1) {
                highlights.put(endIndex + 1, HighlightRole.DONE);
            }
            i--;
            if (i <= beginIndex) {
                beginIndex = newBeginIndex;
                newBeginIndex = endIndex;
                direction = 1; // Change direction to forward
                i = beginIndex;
                done = beginIndex >= endIndex;
            }
        }

        return array;
    }

    @Override
    public String getName() {return "Cocktail Shaker Sort"; }
    
}
