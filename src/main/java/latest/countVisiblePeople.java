package latest;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
/***
 * qq:https://codezym.com/question/139
 *
 */
/
public class countVisiblePeople {

    public List<Integer> countVisiblePeople(int[] heights) {
        int n = heights.length;
        int[] result = new int[n];
        // Stack stores indices of people, keeping heights strictly decreasing
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < n; i++) {
            int currentHeight = heights[i];

            // While the current person is taller than the person on top of the stack
            while (!stack.isEmpty() && currentHeight > heights[stack.peek()]) {
                int poppedIdx = stack.pop();
                result[poppedIdx]++; // The popped person sees the current person
                result[i]++;         // The current person sees the popped person
            }

            // If the stack is NOT empty, it means the person currently on top
            // is TALLER than the current person. They can see each other over
            // the heads of anyone who was just popped!
            if (!stack.isEmpty()) {
                result[stack.peek()]++; // The taller person on stack sees current
                result[i]++;            // Current person sees the taller person
            }

            // Push the current index onto the stack
            stack.push(i);
        }

        // Convert to the required List format
        List<Integer> finalResult = new ArrayList<>();
        for (int val : result) {
            finalResult.add(val);
        }
        return finalResult;
    }

}
