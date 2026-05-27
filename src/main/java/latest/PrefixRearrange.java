package latest;

import java.util.Arrays;

/**
 * You are given an array of strings:
 * ["ad", "awe", "cat", "apple", "dog", ...]
 * You are also provided with an API:
 * bool isValid(string s)
 * This API internally contains a constant string P and returns true if P is a prefix of s.
 * Example:
 * P = "a" isValid("ad") -> true isValid("awe") -> true isValid("apple")-> true isValid("cat") -> false isValid("dog") -> false
 * Your task is to rearrange the array so that all valid strings appear at the beginning, while minimizing the number
 * of movements in-memory where the array is stored. The relative order of valid strings does not necessarily need to be preserved
 *
 *  Approach: use two pointer one at start and another at end; inreament left till isValid true if flase swap with right and decrement right
 *  //TC: O(n*k); k-> is time take is Valid where length of Prefix is k
 *  sc: o(1)
 * */


    public class PrefixRearrange {

        // Mocking the API structure provided in the problem
        private static final String P = "a";
        public static boolean isValid(String s) {
            return s != null && s.startsWith(P);
        }

        public static void rearrangeArray(String[] arr) {
            if (arr == null || arr.length <= 1) {
                return;
            }

            int left = 0;
            int right = arr.length - 1;

            while (left <= right) {
                if (isValid(arr[left])) {
                    // Already in the correct section, move forward
                    left++;
                } else {
                    // Invalid element found! Swap it to the end of the array.
                    // We don't increment 'left' yet because the new element
                    // swapped into 'left' needs to be validated in the next iteration.
                    swap(arr, left, right);
                    right--;
                }
            }
        }

        private static void swap(String[] arr, int i, int j) {
            String temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }

        public static void main(String[] args) {
            String[] words = {"ad", "awe", "cat", "apple", "dog", "bat"};

            System.out.println("Before: " + Arrays.toString(words));
            rearrangeArray(words);
            System.out.println("After:  " + Arrays.toString(words));
        }
    }

