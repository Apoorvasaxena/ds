package latest;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**11: https://prachub.com/coding-questions/check-if-all-substrings-are-dictionary-words
 * You are given a string s (letters only) and access to an English dictionary dict (a set of valid words).
 *
 * Return true if every contiguous substring of s with length >= 3 is a valid dictionary word (i.e., for all i,
 * j with 0 <= i <= j < n and j - i + 1 >= 3, s[i..j] ∈ dict). Otherwise return false.
 *
 * Solution uses baktracking to get all substring of length >= 3 and keeps checking if it find any invalid substring it returns
 * //TC : O(2 ^N-3) : we explore all substrings of leng >=3
 * SC: O(n) -> len of the string = recursion stack
 * */

public class CheckIfAllSubstringsAreDictWords {
    public boolean solution(String s, List<String> dictionary) {
        // Base rule: If length is less than 3, return true automatically
        if (s == null || s.length() < 3) {
            return true;
        }

        // Convert dictionary to a HashSet for O(1) lookups
        Set<String> dictionarySet = new HashSet<>(dictionary);

        // Store all unique subsequences we generate to avoid duplicate checks
        Set<String> generatedSubsequences = new HashSet<>();

        // Start backtracking to find all distinct subsequences
        return generateAndCheckSubsequences(s, 0, new StringBuilder(), dictionarySet, generatedSubsequences);
    }

    private boolean generateAndCheckSubsequences(String s, int index, StringBuilder current,
                                                 Set<String> dictionarySet, Set<String> generatedSubsequences) {

        // If the current built string is a valid subsequence (length >= 3)
        if (current.length() >= 3) {
            String subsequenceStr = current.toString();

            // If we haven't processed this exact subsequence string yet
            if (!generatedSubsequences.contains(subsequenceStr)) {
                generatedSubsequences.add(subsequenceStr);

                // CRUCIAL CHECK: If it's missing from the dictionary, fail immediately!
                if (!dictionarySet.contains(subsequenceStr)) {
                    return false;
                }
            }
        }

        // Backtracking loop to pick the next characters
        for (int i = index; i < s.length(); i++) {
            current.append(s.charAt(i)); // Choose

            // Explore deeper. If a downstream path fails, pass the false up the chain instantly
            if (!generateAndCheckSubsequences(s, i + 1, current, dictionarySet, generatedSubsequences)) {
                return false;
            }

            current.deleteCharAt(current.length() - 1); // Un-choose (Backtrack)
        }

        return true;
    }
}
