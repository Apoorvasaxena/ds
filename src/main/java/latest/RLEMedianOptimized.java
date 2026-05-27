package latest;

import java.util.*;
/***
 *qq:Find the median of two run-length encoded (RLE) arrays sorted by value
 * Approach: using prefix sum find total elements in both list, the median will be k = n/2 (if total is odd) or (n/2+n/2+1)/2
 * Use TreeMap to Collect all unique candidate values across both arrays; the kth value of this sorted array
 * Use this value as test value : Binary search for the largest block index whose value is <= testValue ; return count from prefixSum and determine "rank"
 *  if (rank >= k) -> element will be in left else in right
 *  TC: O(log^2(M+N)) -> log ^2 for two netsted binRY SEARCH (M+N) is the total unique lements
 * SC: o(m+n) -> same for prefix[], treeSet , recurssion call stack : The binary search is written iteratively (while (lo < hi)),
 * and the internal countLeq is also an iterative binary search. This means the call stack space is a flat o(1)
 */

public class RLEMedianOptimized {

    // Clean Record representation for Run-Length Encoded blocks
    public record Run(int value, int count) {}

    public static double findMedian(List<Run> a, List<Run> b) {
        // 1. Precompute Prefix Sum arrays for both lists to allow O(log N) count lookups
        long[] prefixA = new long[a.size() + 1];
        long[] prefixB = new long[b.size() + 1];

        for (int i = 0; i < a.size(); i++) prefixA[i + 1] = prefixA[i] + a.get(i).count();
        for (int i = 0; i < b.size(); i++) prefixB[i + 1] = prefixB[i] + b.get(i).count();

        long totalLen = prefixA[a.size()] + prefixB[b.size()];

        // 2. Determine median components based on length parity
        if (totalLen % 2 == 1) {
            return findKth(a, prefixA, b, prefixB, totalLen / 2 + 1);
        } else {
            double mid1 = findKth(a, prefixA, b, prefixB, totalLen / 2);
            double mid2 = findKth(a, prefixA, b, prefixB, totalLen / 2 + 1);
            return (mid1 + mid2) / 2.0;
        }
    }

    // Find the k-th smallest element (1-indexed) across both RLE arrays using Value Binary Search
    private static double findKth(List<Run> a, long[] prefixA, List<Run> b, long[] prefixB, long k) {
        // Collect all unique candidate values across both arrays
        TreeSet<Integer> candidates = new TreeSet<>();
        for (Run r : a) candidates.add(r.value());
        for (Run r : b) candidates.add(r.value());

        List<Integer> sortedValues = new ArrayList<>(candidates);

        // Binary search over distinct scalar values
        int lo = 0, hi = sortedValues.size() - 1;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            int testValue = sortedValues.get(mid);

            // Count how many elements are <= testValue using highly optimized O(log N) Binary Search
            long rank = countLeq(a, prefixA, testValue) + countLeq(b, prefixB, testValue);

            if (rank >= k) {
                hi = mid; // This value satisfies the rank; try to find a smaller one
            } else {
                lo = mid + 1; // Not enough elements; search higher values
            }
        }
        return sortedValues.get(lo);
    }

    // Highly optimized O(log N) lookup to count elements <= val using Prefix Sums
    private static long countLeq(List<Run> runs, long[] prefixSums, int val) {
        int lo = 0, hi = runs.size() - 1;
        int targetIdx = -1;

        // Binary search for the largest block index whose value is <= val
        while (lo <= hi) {
            int mid = (lo + hi) / 2;
            if (runs.get(mid).value() <= val) {
                targetIdx = mid;
                lo = mid + 1; // Push right to see if a closer, valid block exists
            } else {
                hi = mid - 1;
            }
        }

        if (targetIdx == -1) return 0;
        return prefixSums[targetIdx + 1];
    }

    // Main Testing Framework
    public static void main(String[] args) {
        System.out.println("--- Running Run-Length Encoded Median Tests --- \n");

        // Test 1: Split Targets across separate arrays (The Even Parity Trap)
        // Array A: [10, 10]
        // Array B: [20, 20]
        // Merged:  [10, 10, 20, 20] -> Median should be (10 + 20) / 2 = 15.0
        List<Run> a1 = List.of(new Run(10, 2));
        List<Run> b1 = List.of(new Run(20, 2));
        System.out.println("Test 1 Result: " + findMedian(a1, b1) + " (Expected: 15.0)");


        // Test 2: Standard Interleaved Even Parity Array
        // Array A: [10, 10, 10, 30, 30]
        // Array B: [20, 20, 20, 20, 40]
        // Merged:  [10, 10, 10, 20, 20, 20, 20, 30, 30, 40] -> Median at Index 4 & 5 (20, 20) -> 20.0
        List<Run> a2 = List.of(new Run(10, 3), new Run(30, 2));
        List<Run> b2 = List.of(new Run(20, 4), new Run(40, 1));
        System.out.println("Test 2 Result: " + findMedian(a2, b2) + " (Expected: 20.0)");


        // Test 3: Odd Total Length
        // Array A: [5, 5, 5, 5, 5] (Count: 5)
        // Array B: [10, 10, 15, 15] (Count: 4)
        // Merged:  [5, 5, 5, 5, 5, 10, 10, 15, 15] -> Total = 9. Median at index 4 -> 5.0
        List<Run> a3 = List.of(new Run(5, 5));
        List<Run> b3 = List.of(new Run(10, 2), new Run(15, 2));
        System.out.println("Test 3 Result: " + findMedian(a3, b3) + " (Expected: 5.0)");


        // Test 4: One completely dominant high-volume block
        // Array A: [1, 1, 1, ..., 1] (Count: 1,000,000)
        // Array B: [2, 3]
        // Merged: Median stays deep inside the pool of 1s -> 1.0
        List<Run> a4 = List.of(new Run(1, 1000000));
        List<Run> b4 = List.of(new Run(2, 1), new Run(3, 1));
        System.out.println("Test 4 Result: " + findMedian(a4, b4) + " (Expected: 1.0)");
    }
}
