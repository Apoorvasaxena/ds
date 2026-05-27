package org.example;

public class LongestPalindromicSubs
{
    public static String longestPalindrome(String s) {
        if (s == null || s.length() < 1) {
            return "";
        }

        String longest = "";

        for (int i = 0; i < s.length(); i++) {
            // Odd-length palindrome (single center)
            String oddPalindrome = expandAroundCenter(s, i, i);
            // Even-length palindrome (two centers)
            String evenPalindrome = expandAroundCenter(s, i, i + 1);

            // Update the longest palindrome found
            if (oddPalindrome.length() > longest.length()) {
                longest = oddPalindrome;
            }
            if (evenPalindrome.length() > longest.length()) {
                longest = evenPalindrome;
            }
        }

        return longest;
    }

    private static String expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        // Return the palindromic substring
        return s.substring(left + 1, right);
    }

    public static void main(String[] args) {
        LongestPalindromicSubs.longestPalindrome("babad");
    }
}
