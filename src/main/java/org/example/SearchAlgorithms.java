package org.example;

public class SearchAlgorithms {

    // 03 & 06. Sequential search with comparison counter
    public static SearchResult sequentialSearch(int[] data, int target) {
        int comparisons = 0;
        for (int i = 0; i < data.length; i++) {
            comparisons++;
            if (data[i] == target) {
                return new SearchResult(i, comparisons);
            }
        }
        return new SearchResult(-1, comparisons);
    }

    // 05 & 06. Binary search with comparison counter (requires sorted data)
    public static SearchResult binarySearch(int[] data, int target) {
        int left = 0;
        int right = data.length - 1;
        int comparisons = 0;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            comparisons++;
            if (data[mid] == target) {
                return new SearchResult(mid, comparisons);
            } else if (data[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return new SearchResult(-1, comparisons);
    }
}
