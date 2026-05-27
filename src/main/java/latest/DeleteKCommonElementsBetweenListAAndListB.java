package latest;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/***
 *qq: https://prachub.com/coding-questions/remove-elements-to-avoid-k-prefix-duplicates
 * Given two integer lists listA and listB and an integer k (0 <= k <= len(listA)), delete elements from listB
 * (while preserving the order of the remaining elements) so that the first k elements of the new listB share no
 * value with the first k elements of listA. Among all such results, return the one with the minimum number of
 * deletions (equivalently, keep the earliest k elements of listB that are not in listA[:k], and then keep all remaining elements).
 * If listB contains fewer than k values not present in listA[:k], return an empty list.
 *
 * Sol: Create a hash set of the first k values from listA to act as the forbidden set.
 * Scan listB left-to-right: keep elements not in the forbidden set until you have collected k such elements;
 * skip any forbidden elements encountered before that. After collecting k safe elements,
 * simply append all remaining elements because they cannot change the first k of the output.
 * If there are fewer than k safe elements in listB, return an empty list since no valid configuration exists.
 *
 * TC : O(len(listA) + len(listB))
 * SC: o(K)
 */

public class DeleteKCommonElementsBetweenListAAndListB {
    public int[] remove_k_prefix_overlap(int[] arrayA, int[] arrayB, int k) {
        // If k is zero, the constraint is vacuously satisfied; return arrayB unchanged.
        if (k <= 0) {
            return arrayB.clone(); // Equivalent to listB.copy()
        }

        // forbidden = set(listA[:k])
        Set<Integer> forbidden = new HashSet<>();
        int limitA = Math.min(k, arrayA.length);
        for (int i = 0; i < limitA; i++) {
            forbidden.add(arrayA[i]);
        }

        List<Integer> result = new ArrayList<>();
        int safe = 0;

        // for x in listB:
        for (int x : arrayB) {
            if (safe < k) {
                if (!forbidden.contains(x)) {
                    result.add(x);
                    safe += 1;
                }
                // else: delete (skip) this element
            } else {
                // Already have k safe elements at the front; keep the rest unchanged
                result.add(x);
            }
        }

        // If we couldn't gather k safe elements, it's impossible; return empty list
        if (safe < k) {
            return new int[0];
        }

        // Convert the dynamic List back into the required primitive int[] array
        int[] finalArray = new int[result.size()];
        for (int i = 0; i < result.size(); i++) {
            finalArray[i] = result.get(i);
        }

        return finalArray;
    }
}
