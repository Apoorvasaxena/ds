package latest;

import java.util.Arrays;
import java.util.List;
/***
 * qq: https://codezym.com/question/141
 */

public class LongestConstrainedPath {
        private static final int[][] DIRECTIONS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        private int maxPathSeen = 0;
        int[][] grid;

        public int longestConstrainedPath(List<String> list) {
            if(list ==null){
                return 0;
            }
            int rows = list.size();
            int cols = list.getFirst().split(",").length;
            this.grid = new int[rows][cols];
            int[][] memo = new int[rows][cols];


            for (int i = 0; i < rows; i++) {
                String[] tokens = list.get(i).split(",");
                for (int j = 0; j < cols; j++) {
                    grid[i][j] = Integer.parseInt(tokens[j].trim());
                }
            }
            for (int[] row : memo) {
                Arrays.fill(row, -1);
            }
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    int currentPathLength = calculatePathDFS(grid, r, c, memo);
                    maxPathSeen = Math.max(maxPathSeen, currentPathLength);
                }
            }
            return maxPathSeen;
        }

        private int calculatePathDFS(int[][] grid, int r, int c, int[][] memo) {
            // Base Case 1: If we already solved this coordinate before, return it instantly!
            if (memo[r][c] != -1) {
                return memo[r][c];
            }

            int currentCellMax = 1; // Every single cell is a valid path of length 1 by itself

            // Explore all 4 neighbors
            for (int[] dir : DIRECTIONS) {
                int nextRow = r + dir[0];
                int nextCol = c + dir[1];

                // In-bounds verification
                if (nextRow >= 0 && nextRow < grid.length && nextCol >= 0 && nextCol < grid[0].length) {
                    if (grid[nextRow][nextCol] > grid[r][c]) {
                        // Bubble-it-Up: 1 (for this cell) + whatever the neighbor can achieve
                        int neighborPathLen = 1 + calculatePathDFS(grid, nextRow, nextCol, memo);
                        currentCellMax = Math.max(currentCellMax, neighborPathLen);
                    }
                }
            }

            // Save our hard work into the memo dashboard before returning
            memo[r][c] = currentCellMax;
            return currentCellMax;
        }
    }
