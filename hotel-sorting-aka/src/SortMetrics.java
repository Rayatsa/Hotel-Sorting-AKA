public class SortMetrics {
    private final String algorithmName;
    private final long executionTimeNano;
    private final long comparisons;

    public SortMetrics(String algorithmName, long executionTimeNano, long comparisons) {
        this.algorithmName = algorithmName;
        this.executionTimeNano = executionTimeNano;
        this.comparisons = comparisons;
    }

    public String getAlgorithmName() { return algorithmName; }
    public long getExecutionTimeNano() { return executionTimeNano; }
    public double getExecutionTimeMillis() { return executionTimeNano / 1_000_000.0; }
    public long getComparisons() { return comparisons; }
}