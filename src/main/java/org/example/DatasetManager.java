package org.example;

import java.util.Arrays;
import java.util.Random;

public class DatasetManager {
    private final Random random;

    public DatasetManager(long seed) {
        this.random = new Random(seed);
    }

    // 01. Generates an unsorted array of unique positive integers
    public int[] generateDataset(int size) {
        if (size < 10) {
            throw new IllegalArgumentException("The array must contain at least 10 elements.");
        }

        int[] data = new int[size];
        int currentValue = 0;

        for (int i = 0; i < size; i++) {
            currentValue += random.nextInt(10) + 1;
            data[i] = currentValue;
        }

        // Fisher-Yates shuffle to randomize element order
        for (int i = size - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            int temp = data[i];
            data[i] = data[j];
            data[j] = temp;
        }

        return data;
    }

    // 02. Picks targets: start, middle, end, and a missing value
    public int[] chooseTargets(int[] dataset) {
        int n = dataset.length;
        return new int[] {
                dataset[0],
                dataset[n / 2],
                dataset[n - 1],
                -1
        };
    }

    public String[] getTargetLabels() {
        return new String[] {"Start", "Middle", "End", "Not found"};
    }

    public int[] copyArray(int[] source) {
        return Arrays.copyOf(source, source.length);
    }

    // Displays the full array if length <= 20, otherwise shows the first 10 elements
    public String formatSample(int[] data) {
        if (data.length <= 20) {
            return Arrays.toString(data);
        }
        int[] sample = Arrays.copyOf(data, 10);
        String text = Arrays.toString(sample);
        return text.substring(0, text.length() - 1) + ", ... (" + data.length + " elements)]";
    }
}