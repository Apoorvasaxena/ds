package latest;

/***
 * qq: https://prachub.com/coding-questions/apply-range-overwrite-queries
 * You are given an integer array nums and a list of range-assignment queries.
 * Each query is a tuple (left, right, value), meaning every element from index left to index right inclusive should be set to value.
 *
 * Queries are applied in the given order, so later queries overwrite earlier ones on overlapping positions.
 *
 * Return the final state of the array after processing all queries.
 *
 * A naive O(n * q) simulation may be too slow for large inputs, so your solution should be as efficient as possible.
 *
 * Optimised approach : Union-find
 * Start traversing queries from the last for each index its last occurence is the final value
 * every find operation gives the next avialble index i.e. index that hasnt been overriden yet  in o(1)  without having to traverse the range in between
 *
 *TC: O(1) SC: o(n)
 */

public class ApplyRangeQueriesOverride {
    public int[] assignmentQueries(int[] nums, int[][] queries) {
        int n = nums.length;

        // Pre-populate the result array with original values.
        // If an index is never touched by a query, it safely keeps its original value.
        int[] result = new int[n];
        System.arraycopy(nums, 0, result, 0, n);

        // parent[i] stores the next available (uncolored) index >= i
        int[] parent = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            parent[i] = i;
        }

        // Process queries BACKWARD (from last to first)
        for (int q = queries.length - 1; q >= 0; q--) {
            int left = queries[q][0];
            int right = queries[q][1];
            int value = queries[q][2];

            // Find the first avilable index >= left
            int curr = findNext(left, parent);

            while (curr <= right && curr < n) {
                // Overwrite with the final value
                result[curr] = value;

                // Point this index to the next index's available slot
                parent[curr] = curr + 1;

                // Jump directly to the next available index
                curr = findNext(curr, parent);
            }
        }

        return result;
    }

    // Path compression finds the next available index in effectively O(1) time
    private int findNext(int i, int[] parent) {
        if (parent[i] == i) {
            return i;
        }
        return parent[i] = findNext(parent[i], parent);
    }
    }

