package org.example;

public class Report {

    public void printHeader() {
        System.out.println("=========================================================================");
        System.out.println("                 LAB 09: SEARCH BENCHMARK (JAVA)");
        System.out.println("=========================================================================\n");
    }

    public void printDatasetInfo(int n, String originalSample, String sortedSample, long sortTimeNs) {
        System.out.println("-------------------------------------------------------------------------");
        System.out.println("DATASET SIZE n = " + n);
        System.out.println("  Original (unsorted):   " + originalSample);
        System.out.println("  Sorted (for binary):   " + sortedSample);
        System.out.printf("  Sorting time (Arrays.sort): %d ns (%.4f ms)%n%n",
                sortTimeNs, sortTimeNs / 1_000_000.0);
    }

    public void printTableHeader() {
        System.out.printf("%-10s | %8s | %7s | %8s | %12s | %7s | %8s | %12s%n",
                "Case", "Target", "Seq.Idx", "Seq.Comp", "Seq.Time(ns)",
                "Bin.Idx", "Bin.Comp", "Bin.Time(ns)");
        System.out.println("-----------+----------+---------+----------+--------------+---------+----------+-------------");
    }

    public void printTableRow(String label, int target, SearchResult seq, SearchResult bin) {
        System.out.printf("%-10s | %8d | %7d | %8d | %12.2f | %7d | %8d | %12.2f%n",
                label,
                target,
                seq.getIndex(),
                seq.getComparisons(),
                seq.getAvgTimeNs(),
                bin.getIndex(),
                bin.getComparisons(),
                bin.getAvgTimeNs());
    }

    // 08. Results interpretation for a given dataset size
    public void printInterpretation(int n, double avgCompSeq, double avgCompBin,
                                    double avgTimeSeq, double avgTimeBin) {
        double compRatio = avgCompBin > 0 ? avgCompSeq / avgCompBin : 0;
        double timeRatio = avgTimeBin > 0 ? avgTimeSeq / avgTimeBin : 0;

        System.out.println("\n  Interpretation (n = " + n + "):");
        System.out.printf("  * Avg comparisons -> Sequential: %.2f | Binary: %.2f (binary does %.2fx fewer)%n",
                avgCompSeq, avgCompBin, compRatio);
        System.out.printf("  * Avg time        -> Sequential: %.2f ns | Binary: %.2f ns (%.2fx difference)%n%n",
                avgTimeSeq, avgTimeBin, timeRatio);
    }

    public void printGeneralConclusion() {
        System.out.println("=========================================================================");
        System.out.println("COMPARATIVE CONCLUSION");
        System.out.println("=========================================================================");
        System.out.println("- Sequential search O(n): does not require sorting, making it practical");
        System.out.println("  for very small arrays (e.g., n = 10) or single one-off lookups.");
        System.out.println("- Binary search O(log n): drastically reduces comparisons and execution");
        System.out.println("  time as n grows, but requires sorting the data first O(n log n). It");
        System.out.println("  pays off when multiple searches are performed on the same dataset.");
    }
}