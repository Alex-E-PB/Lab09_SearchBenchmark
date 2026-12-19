package org.example;

import java.util.Arrays;

public class BenchmarkTimer {
    private static final int WARMUP_RUNS = 50;
    private final int repetitions;
    // Prevents the JVM (JIT) from optimizing away search calls
    private static volatile int sink;

    public BenchmarkTimer(int repetitions) {
        this.repetitions = repetitions;
    }

    // 04 & 07. Sorts the array in place and returns elapsed time in nanoseconds
    public long sortAndMeasure(int[] data) {
        long start = System.nanoTime();
        Arrays.sort(data);
        long end = System.nanoTime();
        return end - start;
    }

    // 07. Measures average execution time for sequential search
    public SearchResult measureSequential(int[] data, int target) {
        int acc = 0;
        for (int i = 0; i < WARMUP_RUNS; i++) {
            acc += SearchAlgorithms.sequentialSearch(data, target).getIndex();
        }

        SearchResult lastResult = new SearchResult(-1, 0);
        long start = System.nanoTime();
        for (int i = 0; i < repetitions; i++) {
            lastResult = SearchAlgorithms.sequentialSearch(data, target);
            acc += lastResult.getIndex();
        }
        long end = System.nanoTime();
        sink = acc;

        lastResult.setAvgTimeNs((double) (end - start) / repetitions);
        return lastResult;
    }

    // 07. Measures average execution time for binary search
    public SearchResult measureBinary(int[] data, int target) {
        int acc = 0;
        for (int i = 0; i < WARMUP_RUNS; i++) {
            acc += SearchAlgorithms.binarySearch(data, target).getIndex();
        }

        SearchResult lastResult = new SearchResult(-1, 0);
        long start = System.nanoTime();
        for (int i = 0; i < repetitions; i++) {
            lastResult = SearchAlgorithms.binarySearch(data, target);
            acc += lastResult.getIndex();
        }
        long end = System.nanoTime();
        sink = acc;

        lastResult.setAvgTimeNs((double) (end - start) / repetitions);
        return lastResult;
    }
}