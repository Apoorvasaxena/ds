package latest;

/**A dp approach - O(n) Tc
 * O(1) Space
 *Logic  Base Case: Every element $nums[i]$ is a good subarray by itself.
 *So, $dp[i] = nums[i]
 *  initially.Transition:If nums[i] - nums[i-1] == 1 or -1:Check if it continues the same difference:
 *  (nums[i] - nums[i-1]) == (nums[i-1] - nums[i-2]).
 *  If the difference is the same, nums[i] extends all "good" subarrays that ended at i-1.
 *  The sum of these new subarrays is dp[i-1] + (nums[i] * length of current chain).
 *  If the difference is different (e.g., sequence was increasing then starts decreasing),
 *  the only new "good" multi-element subarray is [nums[i-1], nums[i]].
 * */
public class ArithematicGoodSubArraySumOptimised {

    public static long solve(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        int n = nums.length;
        long totalSum = nums[0];

        long prevDp = nums[0]; // Sum of good subarrays ending at i-1
        int prevLen = 1;       // Length of good sequence ending at i-1
        int prevDiff = 0;      // The common difference of the sequence ending at i-1

        for (int i = 1; i < n; i++) {
            int currentDiff = nums[i] - nums[i - 1];
            long currentDp;
            int currentLen;

            if (currentDiff == 1 || currentDiff == -1) {
                if (currentDiff == prevDiff) {
                    // Extension of the same pattern
                    currentLen = prevLen + 1;
                    currentDp = prevDp + ((long) nums[i] * currentLen);
                } else {
                    // New pattern starts (or first pattern after a break)
                    currentLen = 2;
                    currentDp = (long) nums[i] + (nums[i] + nums[i - 1]);
                }
                prevDiff = currentDiff;
            } else {
                // Sequence broken
                currentLen = 1;
                currentDp = nums[i];
                prevDiff = 0;
            }

            totalSum += currentDp;
            prevDp = currentDp;
            prevLen = currentLen;
        }

        return totalSum;
        }

        public static void main(String[] args) {
            int[] nums = {1, 2,2};
            System.out.println("Result: " + solve(nums)); // Output: 73
        }
}
