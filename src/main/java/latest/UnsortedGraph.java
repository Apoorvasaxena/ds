package latest;

// An extension of GraphConstructor
//TC: o(nlogn)
import java.util.*;

public class UnsortedGraph {

    // Helper class to map values to their original indices
    static class NodePair {
        int value;
        int originalIndex;

        NodePair(int value, int originalIndex) {
            value = value;
            originalIndex = originalIndex;
        }
    }

    public static List<Set<Integer>> constructGraphUnsorted(int[] arr, int diff) {
        List<Set<Integer>> adjList = new ArrayList<>();
        if (arr == null || arr.length == 0) return adjList;

        int n = arr.length;

        // Initialize adjacency list using original tracking size
        for (int i = 0; i < n; i++) {
            adjList.add(new HashSet<>());
        }

        // 1. Pair values with their original indices
        NodePair[] pairs = new NodePair[n];
        for (int i = 0; i < n; i++) {
            pairs[i] = new NodePair(arr[i], i);
        }

        // 2. Sort based on the element values O(N log N)
        Arrays.sort(pairs, Comparator.comparingInt(p -> p.value));

        // 3. Sliding Window on the sorted pairs O(N)
        int j = 0;
        for (int i = 0; i < n; i++) {
            //start j with i for every fresh round to avoid comparing past values
            if (j < i) {
                j = i;
            }

            while (j < n && pairs[j].value - pairs[i].value <= diff) {
                if (i != j) {
                    // Map back to their original structural indices!
                    int u = pairs[i].originalIndex;
                    int v = pairs[j].originalIndex;
                    adjList.get(u).add(v);
                    adjList.get(v).add(u);
                }
                j++;
            }
            // to evaluate border element correctly: the above while will end on a element larger than: pairs[j].value - pairs[i].value <= diff
            // to evaluate this element correctly we reset j to j-1 for new i
            if (j > i) {
                j--;
            }
        }

        return adjList;
    }
}