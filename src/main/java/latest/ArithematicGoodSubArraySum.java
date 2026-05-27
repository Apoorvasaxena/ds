package latest;
/*
* Problem - An arithmetic sequence is a list of numbers with a definite pattern. If you take any number in the sequence
* then subtract it from the previous one, the difference is always a constant. A good arithmetic sequence is an
*  arithmetic sequence with a common difference of either 1 or -1. For example, [4, 5, 6] is a good arithmetic sequence.
*  So is [6, 5, 4], [10, 9], or [-3, -2, -1]. But, [1, 2, 1] (no common difference) or [3, 7] (common difference is 4)
* is NOT. Implied, any sequence that has only one element is a good arithmetic sequence.
* For example, [4] is a good arithmetic sequence. Given an integer array nums, return the sum of the sums of
* each subarray that is a good arithmetic sequence. Example: Given nums = [7, 4, 5, 6, 5]. Each of the following
* subarrays is a good arithmetic sequence: [7], [4], [5], [6], [5], [4, 5], [5, 6], [6, 5], [4, 5, 6]
*  The sums of these subarrays are: 7, 4, 5, 6, 5, 4 + 5 = 9, 5 + 6 = 11, 6 + 5 = 11, 4 + 5 + 6 = 15
* Thus, the answer is the sum of all the sums above, which is: 7 + 4 + 5 + 6 + 5 + 9 + 11 + 11 + 15 = 73.
 *
* */

//This is an O(n square) solution
public class ArithematicGoodSubArraySum {

    public static long solve(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        long totalSum = 0;
        int n = nums.length;

        // Tracks the length of the current increasing and decreasing sequences
        // ending at the current index.
        int incLen = 1;
        int decLen = 1;

        // Every single element is a subarray. Add them all first.
        for (int num : nums) {
            totalSum += num;
        }

        for (int i = 1; i < n; i++) {
            int diff = nums[i] - nums[i - 1];

            if (diff == 1) {
                // Current element extends an increasing sequence
                incLen++;
                decLen = 1; // Reset decreasing

                // Add sums of all new increasing subarrays ending at i
                // If sequence is [4, 5, 6], at i=6, we add (5+6) and (4+5+6)
                totalSum += addNewSubarrays(nums, i, incLen);

            } else if (diff == -1) {
                // Current element extends a decreasing sequence
                decLen++;
                incLen = 1; // Reset increasing

                // Add sums of all new decreasing subarrays ending at i
                totalSum += addNewSubarrays(nums, i, decLen);

            } else {
                // Sequence broken
                incLen = 1;
                decLen = 1;
            }
        }

        return totalSum;
    }

    /**
     * When a sequence is extended to length L, it creates (L-1) new subarrays
     * ending at the current index (excluding the single element).
     */
    private static long addNewSubarrays(int[] nums, int currentIndex, int length) {
        long addedSum = 0;
        long currentSubarraySum = nums[currentIndex];

        // We look backward from the current index to sum up the new
        // combinations formed by this extension.
        for (int k = 1; k < length; k++) {
            currentSubarraySum += nums[currentIndex - k];
            addedSum += currentSubarraySum;
        }
        return addedSum;
    }

    public static void main(String[] args) {
        int[] nums = {7, 4, 5, 6, 5};
                //{1, 3,2,1,0,-1,-2,43};

        System.out.println("Result: " + solve(nums)); // Expected: 73
    }
}
