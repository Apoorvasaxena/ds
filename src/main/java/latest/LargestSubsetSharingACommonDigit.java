package latest;
/***
 *https://prachub.com/interview-questions/find-largest-subset-sharing-a-common-digit-2
 * You are given a list of two-digit integers (each from 10 to 99, inclusive). You want to select as many numbers as possible in one selection such that:
 *
 * There exists a digit d (0–9) where every selected number contains digit d in at least one position (tens or ones).
 * For example, from [11, 21, 31, 41, 16, 17, 18, 34, 57], you can select 11, 21, 31, 41, 16, 17, 18 (7 numbers) because they all contain digit 1.
 *
 * Return the maximum possible size of such a selection.
 *
 * Approach : keep count of ones digit and seconds digit in a freq array and keep track of maxSize from that array
 * TC: 0(N), sc: o(1)
 *
 */
public class LargestSubsetSharingACommonDigit {
    public int maxDigitSelection(int[] nums) {
        // Tracker for digits 0 through 9
        int[] digitCounts = new int[10];

        for (int num : nums) {
            int tens = num / 10;
            int ones = num % 10;

            // Increment the tens digit tracker
            digitCounts[tens]++;

            // Increment the ones digit tracker ONLY if it is different from tens
            // This avoids double-counting numbers like 11, 22, 33, etc.
            if (ones != tens) {
                digitCounts[ones]++;
            }
        }

        // Find the digit that gathered the maximum amount of numbers
        int maxSelection = 0;
        for (int count : digitCounts) {
            maxSelection = Math.max(maxSelection, count);
        }

        return maxSelection;
    }
}
