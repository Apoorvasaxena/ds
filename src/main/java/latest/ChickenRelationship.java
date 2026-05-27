package latest;

import java.util.*;

/***
 * Given parent-child relationships, determine if two specific nodes (chickens) are related
 *Approach : find LCA : create parentMap //key: child, parent: list of parents // use this map to get all ancenscstors of both A and B
 * find if they have any one common
 * TC: O(n) ; sc: On(n)
 */

public class ChickenRelationship {
    // Helper method to collect all ancestors of a node using BFS/DFS
    private static Set<String> getAncestors(String node, Map<String, List<String>> parentMap) {
        Set<String> ancestors = new HashSet<>();
        Queue<String> queue = new LinkedList<>();

        queue.add(node);

        while (!queue.isEmpty()) {
            String current = queue.poll();

            // If the current node has parents, add them to the queue and ancestor set
            if (parentMap.containsKey(current)) {
                for (String parent : parentMap.get(current)) {
                    if (!ancestors.contains(parent)) { // Prevent infinite loops just in case
                        ancestors.add(parent);
                        queue.add(parent);
                    }
                }
            }
        }
        return ancestors;
    }

    public static boolean areRelated(String[][] pairs, String chickenA, String chickenB) {
        // Step 1: Build the parent lookup map
        Map<String, List<String>> parentMap = new HashMap<>();
        for (String[] pair : pairs) {
            String parent = pair[0];
            String child = pair[1];
            parentMap.putIfAbsent(child, new ArrayList<>());
            parentMap.get(child).add(parent);
        }

        // Step 2: Get all ancestors for both chickens
        Set<String> ancestorsA = getAncestors(chickenA, parentMap);
        Set<String> ancestorsB = getAncestors(chickenB, parentMap);

        // A chicken is automatically related to its direct ancestor/descendant
        if (ancestorsA.contains(chickenB) || ancestorsB.contains(chickenA)) {
            return true;
        }

        // Step 3: Check for a common ancestor intersection
        for (String ancestor : ancestorsA) {
            if (ancestorsB.contains(ancestor)) {
                return true; // Found a common ancestor!
            }
        }

        return false;
    }

    public static void main(String[] args) {
        String[][] parentChildPairs = {
                {"Pete", "John"},
                {"Pete", "Mary"},
                {"Mary", "Red"},
                {"Cluck", "Pip"}
        };

        System.out.println("Are John and Red related? " + areRelated(parentChildPairs, "John", "Red")); // True
        System.out.println("Are John and Pip related? " + areRelated(parentChildPairs, "John", "Pip"));   // False
    }
}
