package latest;
/***
 * qq: https://www.1point3acres.com/interview/problems/8637f99d-d1f6-4e5b-a423-116820dcd044
 * Implement a string decompression function decompress(s: str) -> str.
 *
 * The input contains:
 *
 * lowercase letters a-z
 * parentheses ( and ) denoting a subexpression
 * braces {} that appear immediately after a right parenthesis ) to indicate repeating the parenthesized subexpression
 * Rules:
 *
 * X(Y){k} means output X followed by Y repeated k times.
 * Parentheses may be nested.
 * k is in [2, 99].
 * The input is guaranteed valid (no need to handle malformed parentheses/braces), and { always appears after the matching ).
 * Examples:
 *
 * "a(abc){3}" -> "aabcabcabc"
 * "a(b(c){2}){3}d" -> "abccbccbccd"
 *
 * Approach : Traverse the string character by character: and build "currString"
 *  * - '(': Push the accumulated 'current' string onto the stack to save the outer layer,
 *  * then reset 'current' to look at the inner nested group.
 *  * - ')': Identify the end of a group. Look ahead to check for optional repeating braces '{k}'.
 *  * If found, parse the full multi-digit 'k'; otherwise, default 'k' to 1.
 *  * Repeat the 'current' inner segment 'k' times and append it to the context popped from the stack.
 *  * - 'a-z': Simply append the character to the 'current' active working string.
 *  *
 * TC: o(n+m)
 * We process each character of the input string N exactly once, and appending the characters to
 *  * form the final expanded string takes M operations (where M is the final output length).
 *  * Bound by output size: O(M).
 *  *
 *  * SPACE COMPLEXITY (SC): O(N + M)
 *  * Stack depth can grow up to O(N) in the worst-case of deeply nested parentheses.
 *  * The working StringBuilders temporarily hold segments scaling up to the output size M.
 *  */

import java.util.Stack;

public class StringDecompressor {

    public static String decompress(String s) {
        Stack<StringBuilder> stack = new Stack<>();
        StringBuilder current = new StringBuilder();

        int i = 0;
        while (i < s.length()) {
            char ch = s.charAt(i);

            if (ch == '(') {
                stack.push(current);
                current = new StringBuilder();
                i++;
            }
            else if (ch == ')') {
                i++; // Move past ')'

                int k = 1; // Default multiplier if no {} follows

                // Peek ahead: Is there actually a brace block?
                if (i < s.length() && s.charAt(i) == '{') {
                    i++; // Move past '{'

                    // Parse the full integer k
                    k = 0;
                    while (s.charAt(i) != '}') {
                        k = k * 10 + (s.charAt(i) - '0');
                        i++;
                    }
                    i++; // Move past '}'
                }

                // Repeat the current inner string k times
                String innerSegment = current.toString();
                StringBuilder repeated = new StringBuilder();
                for (int count = 0; count < k; count++) {
                    repeated.append(innerSegment);
                }

                // Bring back the outer layer context and attach the repeated segment
                current = stack.pop().append(repeated);
            }
            else {
                current.append(ch);
                i++;
            }
        }

        return current.toString();
    }

    public static void main(String[] args) {
        // Test with the mixed cases you brought up!
        System.out.println(decompress("a(b(c)a)"));     // Output: abca (k=1 default)
        System.out.println(decompress("a(b(c)a){3}")); // Output: abcabcaabcda
        System.out.println(decompress("a(abc){3}"));   // Output: aabcabcabc
    }
}