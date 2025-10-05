package algorithms;

import metrics.PerformanceTracker;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KadaneTest {

    @Test
    void emptyArray_throws() {
        Kadane k = new Kadane(new PerformanceTracker());
        assertThrows(IllegalArgumentException.class, () -> k.maxSubArray(new int[]{}));
    }

    @Test
    void singleElement() {
        Kadane k = new Kadane(new PerformanceTracker());
        KadaneResult r = k.maxSubArray(new int[]{7});
        assertEquals(7, r.maxSum);
        assertEquals(0, r.start);
        assertEquals(0, r.end);
    }

    @Test
    void mixedArray_classic() {
        Kadane k = new Kadane(new PerformanceTracker());
        KadaneResult r = k.maxSubArray(new int[]{-2,1,-3,4,-1,2,1,-5,4});
        // classic example -> sum 6 at [3..6]
        assertEquals(6, r.maxSum);
        assertEquals(3, r.start);
        assertEquals(6, r.end);
    }

    @Test
    void allNegative_returnsMaxElement() {
        Kadane k = new Kadane(new PerformanceTracker());
        KadaneResult r = k.maxSubArray(new int[]{-8, -3, -6, -2, -5, -4});
        assertEquals(-2, r.maxSum);
        assertEquals(3, r.start);
        assertEquals(3, r.end);
    }

    @Test
    void duplicates_allSame() {
        Kadane k = new Kadane(new PerformanceTracker());
        KadaneResult r = k.maxSubArray(new int[]{5, 5, 5});
        assertEquals(15, r.maxSum);
        assertEquals(0, r.start);
        assertEquals(2, r.end);
    }

    @Test
    void tiesPreferEarlier_whenEqualSums() {
        Kadane k = new Kadane(new PerformanceTracker());
        KadaneResult r = k.maxSubArray(new int[]{2, -1, 2, -1});
        // correct result: 3 on [0..2]
        assertEquals(3, r.maxSum);
        assertEquals(0, r.start);
        assertEquals(2, r.end);
    }
}
