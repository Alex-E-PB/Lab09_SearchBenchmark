package org.example;

public class Main {

    public static void main(String[] args) {
        // Benchmark configuration
        long seed = 42L;
        int repetitions = 1000;
        int[] sizes = {10, 100, 1000, 10000}; // All >= 10 elements

        DatasetManager datasetManager = new DatasetManager(seed);
        BenchmarkTimer timer = new BenchmarkTimer(repetitions);
        Report report = new Report();

        report.printHeader();

        for (int n : sizes) {
            // 01. Generate unsorted dataset
            int[] originalDataset = datasetManager.generateDataset(n);

            // 02. Choose search targets
            int[] targets = datasetManager.chooseTargets(originalDataset);
            String[] labels = datasetManager.getTargetLabels();

            // 04. Copy and sort data while measuring sorting time
            int[] sortedDataset = datasetManager.copyArray(originalDataset);
            long sortTimeNs = timer.sortAndMeasure(sortedDataset);

            // Print dataset evidence and metrics table header
            report.printDatasetInfo(
                    n,
                    datasetManager.formatSample(originalDataset),
                    datasetManager.formatSample(sortedDataset),
                    sortTimeNs
            );
            report.printTableHeader();

            double totalCompSeq = 0;
            double totalCompBin = 0;
            double totalTimeSeq = 0;
            double totalTimeBin = 0;

            for (int i = 0; i < targets.length; i++) {
                int target = targets[i];

                // 03, 06 & 07. Sequential search on original dataset
                SearchResult seqResult = timer.measureSequential(originalDataset, target);

                // 05, 06 & 07. Binary search on sorted dataset
                SearchResult binResult = timer.measureBinary(sortedDataset, target);

                totalCompSeq += seqResult.getComparisons();
                totalCompBin += binResult.getComparisons();
                totalTimeSeq += seqResult.getAvgTimeNs();
                totalTimeBin += binResult.getAvgTimeNs();

                report.printTableRow(labels[i], target, seqResult, binResult);
            }

            // 08. Interpret metrics for this dataset size
            int totalCases = targets.length;
            report.printInterpretation(
                    n,
                    totalCompSeq / totalCases,
                    totalCompBin / totalCases,
                    totalTimeSeq / totalCases,
                    totalTimeBin / totalCases
            );
        }

        // Final comparative conclusion
        report.printGeneralConclusion();
    }
}