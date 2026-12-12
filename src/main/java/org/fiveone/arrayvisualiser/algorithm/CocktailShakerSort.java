package org.fiveone.arrayvisualiser.algorithm;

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
    }

    @Override
    public int[] step() {
        if (done) {
            return array;
        }

        if (direction == 1) {
            if (array[i] > array[i + 1]) {
                swap(i, i + 1);
                newEndIndex = i;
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
            if (array[i] < array[i - 1]) {
                swap(i, i - 1);
                newBeginIndex = i;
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
