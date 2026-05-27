package latest;
/***
 * https://prachub.com/interview-questions/find-mode-in-a-trinary-search-tree
 * You are given the root of a trinary search tree where each node has up to three children:
 *
 * class Node {
 *   int val;
 *   Node left;    // all values < val
 *   Node middle;  // all values = val
 *   Node right;   // all values > val
 * }
 * Assume the tree is intended to satisfy the ordering rules above.
 *
 * Task
 * Return the mode(s) of the tree: the value(s) that occur most frequently among all nodes.
 *
 * If there is one mode, return a single-element list.
 * If multiple values tie for highest frequency, return all such values (in any order).
 * Approach : do a inorder traversal -> process left and mid first(due to bst a no can only repeat at left or mid) , keep track of maxfre -> count same no freq
 * TC:o(n)
 * sc: o(h) h->recursion stack of height
 */
class TreeNode {
    int val;
    TreeNode left, mid, right; // Any or all of these can be null!

    public TreeNode(int val) {
        this.val = val;
    }
}

public class MostFrequentTernary {
    private int maxCount = 0;
    private int mostFrequentValue;

    private int currentCount = 0;
    private int currentValue;
    private boolean isFirst = true; // Tracks the very first unique node visited in a path

    public int findMode(TreeNode root) {
        // Reset tracking variables for a clean run
        maxCount = 0;
        currentCount = 0;
        isFirst = true;

        inOrder(root);
        return mostFrequentValue;
    }

    private void inOrder(TreeNode node) {
        if (node == null) return;

        // 1. Traverse Left (all values < node.val)
        inOrder(node.left);

        // 2. Traverse Middle (all values == node.val)
        inOrder(node.mid);

        // 3. Process the current Node itself
        handleValue(node.val);

        // 4. Traverse Right (all values > node.val)
        inOrder(node.right);
    }

    private void handleValue(int val) {
        if (isFirst) {
            currentValue = val;
            currentCount = 1;
            isFirst = false;
        } else if (val == currentValue) {
            currentCount++;
        } else {
            currentValue = val;
            currentCount = 1;
        }

        // Keep track of the highest frequency seen so far
        if (currentCount > maxCount) {
            maxCount = currentCount;
            mostFrequentValue = currentValue;
        }
    }
}