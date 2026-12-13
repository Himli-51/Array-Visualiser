package org.fiveone.arrayvisualiser.model;

import java.util.HashMap;
import java.util.Map;

public final class AlgorithmFrame {
    public enum HighlightRole {
        READ,
        WRITE,
        DONE
    }

    private final int[] values;
    private final Map<Integer, HighlightRole> highlights;

    public AlgorithmFrame(int[] values, Map<Integer, HighlightRole> highlights) {
        this.values = values.clone();
        Map<Integer, HighlightRole> highlightCopy = new HashMap<>();
        for (Map.Entry<Integer, HighlightRole> highlight : highlights.entrySet()) {
            if (highlight.getKey() < 0 || highlight.getKey() >= values.length) {
                throw new IllegalArgumentException("Highlight index is outside the frame");
            }
            highlightCopy.put(highlight.getKey(), highlight.getValue());
        }
        this.highlights = Map.copyOf(highlightCopy);
    }

    public int size() {
        return values.length;
    }

    public int valueAt(int index) {
        return values[index];
    }

    public int[] values() {
        return values.clone();
    }

    public Map<Integer, HighlightRole> highlights() {
        return highlights;
    }

    public AlgorithmFrame withoutHighlights() {
        return new AlgorithmFrame(values, Map.of());
    }
}
