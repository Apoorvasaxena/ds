package latest;

import java.util.*;

/**qq: https://prachub.com/coding-questions/find-shortest-path-with-blocked-nodes
 * BFS
 * TC and sc : o(v*e)
 * */
public class ShortedtPathAvoidingBlokers {

    public int shortest_blocked_path(int n, int[][] edges, int start, int end, int[] blocked) {
        // 1. Build the blocked set first for O(1) lookups
        Set<Integer> blockedSet = new HashSet<>();
        for (int b : blocked) {
            blockedSet.add(b);
        }

        // 2. Handle immediate base/edge cases safely
        if (blockedSet.contains(start) || blockedSet.contains(end)) {
            return -1;
        }
        if (start == end) {
            return 0;
        }

        // 3. Properly initialize the Adjacency List for N nodes
        List<List<Integer>> adjacencyList = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adjacencyList.add(new ArrayList<>());
        }

        // 4. Populate the undirected edges
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            adjacencyList.get(u).add(v);
            adjacencyList.get(v).add(u);
        }

        // 5. Standard BFS Setup
        Queue<Integer> q = new LinkedList<>();
        boolean[] visited = new boolean[n];

        // Push start node
        q.offer(start);
        visited[start] = true;

        int steps = 0;

        // 6. Layer-by-layer BFS processing
        while (!q.isEmpty()) {
            int size = q.size();

            // Process all nodes at the current distance layer
            for (int i = 0; i < size; i++) {
                int curr = q.poll();

                // Check if we reached the target destination
                if (curr == end) {
                    return steps;
                }

                // Traverse valid neighbors
                for (int neighbor : adjacencyList.get(curr)) {
                    if (!visited[neighbor] && !blockedSet.contains(neighbor)) {
                        visited[neighbor] = true; // Mark visited IMMEDIATELY on push
                        q.offer(neighbor);
                    }
                }
            }
            steps++; // Move to the next distance layer
        }

        // No valid path found
        return -1;
    }
}
