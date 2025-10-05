package algorithms;

import metrics.PerformanceTracker;

/**
 * Kadane's Algorithm (Maximum Subarray) with position tracking.
 * Time: O(n), Space: O(1)
 * Handles:
 *  - empty/null input
 *  - all-negative arrays
 *  - tracks start/end indices of max subarray
 */
public class Kadane {
    private final PerformanceTracker pt;

    public Kadane(PerformanceTracker pt) {
        this.pt = (pt == null) ? new PerformanceTracker() : pt;
        this.pt.addBytes(64); // constant memory bookkeeping
    }

    public KadaneResult maxSubArray(int[] a) {
        if (a == null || a.length == 0)
            throw new IllegalArgumentException("input array must be non-empty");

        pt.incRead();
        long currentSum = a[0];
        int currentStart = 0;
        long bestSum = currentSum;
        int bestStart = 0;
        int bestEnd = 0;
        pt.incUpdate();

        for (int i = 1; i < a.length; i++) {
            int x = a[i];
            pt.incRead();

            long extended = currentSum + x;
            pt.incUpdate();

            // extend or restart
            pt.incComparison();
            if (extended >= x) {
                currentSum = extended;
                pt.incUpdate();
            } else {
                currentSum = x;
                currentStart = i;
                pt.incUpdate();
            }

            // update best
            pt.incComparison();
            if (currentSum > bestSum) {
                bestSum = currentSum;
                bestStart = currentStart;
                bestEnd = i;
                pt.incUpdate();
            }
        }

        return new KadaneResult(bestSum, bestStart, bestEnd);
    }
}
