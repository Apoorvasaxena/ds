package org.example;
/** Time : O(n×maxHeight)
 * Worst case: If maxHeight ≈ n, then O(n²).
 * Best case: If maxHeight is small, it is O(n).
 * Average case: Typically O(n × maxHeight), which depends on the terrain heights.
 *
 * space: O(n × maxHeight).
 * */
public class TerrainPrinter {

        public static void main(String[] args) {
            int[] heights = {5,4,3,2,1,3,4,0,3,4}; // Example terrain heights
            System.out.println(printTerrain(heights));
        }

    public static String printTerrain(int[] heights) {
        int maxHeight = 0;
        for (int h : heights) {
            maxHeight = Math.max(maxHeight, h);
        }

        StringBuilder sb = new StringBuilder();
        for (int row = maxHeight; row > 0; row--) {
            for (int height : heights) {
                sb.append(height >= row ? "+" : " ");
            }
            sb.append('\n');
        }

        // Add base layer
        sb.append("+".repeat(heights.length)).append('\n');

        return sb.toString();
    }


    }

