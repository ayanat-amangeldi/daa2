package algorithms;

public final class KadaneResult {
    public final long maxSum;
    public final int start; // inclusive
    public final int end;   // inclusive

    public KadaneResult(long maxSum, int start, int end) {
        this.maxSum = maxSum;
        this.start = start;
        this.end = end;
    }

    @Override
    public String toString() {
        return "KadaneResult{maxSum=" + maxSum + ", start=" + start + ", end=" + end + "}";
    }
}
