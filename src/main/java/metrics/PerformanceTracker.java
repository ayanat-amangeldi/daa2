package metrics;

/**
 * Tracks performance metrics: reads, writes, comparisons, updates, swaps, and time.
 * Not all counters apply to every algorithm — for Kadane, swaps = 0.
 */
public class PerformanceTracker {
    private long reads;
    private long writes;
    private long comparisons;
    private long updates;
    private long swaps;
    private long bytesAllocated;

    private long startNs;
    private long endNs;

    public void start() { startNs = System.nanoTime(); }
    public void stop() { endNs = System.nanoTime(); }

    public void incRead() { reads++; }
    public void incWrite() { writes++; }
    public void incComparison() { comparisons++; }
    public void incUpdate() { updates++; }
    public void incSwap() { swaps++; }
    public void addBytes(long b) { bytesAllocated += b; }

    public long timeNs() { return endNs - startNs; }
    public long reads() { return reads; }
    public long writes() { return writes; }
    public long comparisons() { return comparisons; }
    public long updates() { return updates; }
    public long swaps() { return swaps; }
    public long bytesAllocated() { return bytesAllocated; }
}
