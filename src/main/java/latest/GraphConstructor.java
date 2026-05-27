package latest;

import java.util.*;
/**
 * Given a sorted array arr of size N, and an integer diff, construct an undirected graph where each node represents an index.
 * Connect nodes i and j if |arr[i] - arr[j]| <= diff. You are given a list of queries [u, v].
 * Return a list of booleans indicating whether there is a path between u and v.
 *
 * Example: arr = [1, 2, 3, 6]; diff = 2; queries = [[0, 2], [1, 3]]
 *
 * Output: [True, False]
 *Approach : use sliding window to create graph in on(n) since array is sorted
 * tc:o(n); sc o(v+e)
 * follow up : what if array sorted in descending order : just sliding window condition shoudl be revered : while (j < n && arr[i] - arr[j] <= diff)
 * or to use same code use Math.abs(arr[i] - arr[j] <= diff))
 * follow up 2: what if array unsorted : see UnsortedGraph
 * */
public class GraphConstructor {

    public static List<Set<Integer>> constructGraph(int[] arr, int diff) {
        List<Set<Integer>> adjList = new ArrayList<>();

        // Handle empty or null array edge case
        if (arr == null || arr.length == 0) {
            return adjList;
        }

        int n = arr.length;

        // Initialize the adjacency list with empty HashSets
        for (int i = 0; i < n; i++) {
            adjList.add(new HashSet<>());
        }

        // Sliding window pointer
        int j = 0;

        for (int i = 0; i < n; i++) {
            // 1. Move j forward to find the start of the valid window for i.
            // Since arr is sorted, j will never need to backtrack behind i.
            if (j < i) {
                j = i;
            }

            // 2. Expand the window j forward as long as the condition is met
            while (j < n && arr[j] - arr[i] <= diff) {
                if (i != j) {
                    adjList.get(i).add(j);
                    adjList.get(j).add(i); // Undirected graph connection
                }
                j++;
            }

            // 3. Crucial step: After the while loop, j has gone ONE element too far.
            // We step j back by 1 so the next iteration (i+1) can check elements
            // starting from the end of this current window.
            if (j > i) {
                j--;
            }
        }

        return adjList;
    }

    // Helper method to answer the queries using the generated graph
    public static boolean handleQuery(List<Set<Integer>> adjList, int u, int v) {
        if (u < 0 || u >= adjList.size() || v < 0 || v >= adjList.size()) {
            return false;
        }
        return adjList.get(u).contains(v);
    }

    public static void main(String[] args) {
        // Test Case
        int[] arr = {1, 3, 6, 10, 11, 15};
        int diff = 4;

        // Construct the graph
        List<Set<Integer>> graph = constructGraph(arr, diff);

        // Print the Adjacency List
        System.out.println("--- Generated Adjacency List ---");
        for (int i = 0; i < graph.size(); i++) {
            System.out.println("Node " + i + " (val=" + arr[i] + "): " + graph.get(i));
        }

        // Test Queries [u, v]
        System.out.println("\n--- Query Results ---");
        int[][] queries = {{0, 1}, {1, 3}, {3, 4}}; // (1,3)->diff 2<=4, (3,10)->diff 7>4, (10,11)->diff 1<=4

        for (int[] q : queries) {
            boolean result = handleQuery(graph, q[0], q[1]);
            System.out.println("Edge exists between index " + q[0] + " and " + q[1] + "? " + result);
        }
    }
}