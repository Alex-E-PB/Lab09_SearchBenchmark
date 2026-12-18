package org.example;

public class SearchResult {
    private final int index;
    private final int comparisons;
    private double avgTimeNs;

    public SearchResult(int index, int comparisons) {
        this.index = index;
        this.comparisons = comparisons;
        this.avgTimeNs = 0.0;
    }

    public int getIndex() {
        return index;
    }

    public int getComparisons() {
        return comparisons;
    }

    public double getAvgTimeNs() {
        return avgTimeNs;
    }

    public void setAvgTimeNs(double avgTimeNs) {
        this.avgTimeNs = avgTimeNs;
    }
}