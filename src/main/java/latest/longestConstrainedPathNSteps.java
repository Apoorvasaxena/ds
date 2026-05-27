package latest;

import java.util.ArrayList;
import java.util.List;


/** Custom problem : An extrapolation of longestConstrainedPath : /https://codezym.com/question/141
 *
 * You are finding the longest valid path of unique cells in an $M \times M$ grid.From any cell, you can move Up, Down,
 * Left, or Right.Your path history can be represented as an ordered sequence of values: $P = [v_1, v_2, v_3, , v_k]$,
 * where v_k is the value of the cell you are currently standing on.To step onto a neighboring cell with value X
 * :The Lookback Constrained Condition: x must be less than or equal to at least one of the values encountered in your last $N$ steps.
 * */
public class longestConstrainedPathNSteps {
    private static final int[][] DIRECTIONS = {
            {-1, 0}, // Up
            {1, 0},  // Down
            {0, -1}, // Left
            {0, 1}   // Right
    };

    private int globalMax = 0;

    public int longestConstrainedPath(List<String> gridRows, int n) {

        if (gridRows == null || gridRows.isEmpty() || gridRows.get(0).isEmpty()) {
            return 0;
        }

        // Parse from the List wrapper
        int rows = gridRows.size();
        int cols = gridRows.get(0).split(",").length;
        int[][] grid = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            String[] tokens = gridRows.get(i).split(",");
            for (int j = 0; j < cols; j++) {
                grid[i][j] = Integer.parseInt(tokens[j].trim());
            }
        }

        boolean[][] visited = new boolean[rows][cols];
        globalMax = 0;
        for (int i = 0; i < rows; i++) {
            // FIXED: Changed inner loop condition from 'i < cols' to 'j < cols'
            for (int j = 0; j < cols; j++) {
                globalMax = Math.max(globalMax, explorePathDFS(i, j, n, new ArrayList<Integer>(), visited, grid));
            }
        }
        return globalMax;
    }

    private int explorePathDFS(int i, int j, int n, ArrayList<Integer> history, boolean[][] visited, int[][] grid) {

        int maxFromHere = 1;

        visited[i][j] = true;
        history.add(grid[i][j]);
        for (int[] d : DIRECTIONS) {
            int newR = i + d[0];
            int newC = j + d[1];
            if (isValid(newR, newC, n, history, grid, visited)) {
                int currLen = 1 + explorePathDFS(newR, newC, n, history, visited, grid);
                maxFromHere = Math.max(maxFromHere, currLen);
            }
        }
        visited[i][j] = false;
        history.remove(history.size() - 1);
        return maxFromHere;
    }

    private boolean isValid(int r, int c, int n, List<Integer> history, int[][] grid, boolean[][] visited) {
        if (r >= 0 && r < grid.length && c >= 0 && c < grid[0].length && !visited[r][c]) {
            // FIXED: Enforce sliding window boundary limit (only look at the last N elements)
            int startIdx = Math.max(0, history.size() - n);

            for (int i = history.size() - 1; i >= startIdx; i--) {
                if (history.get(i) >= grid[r][c]) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        List<String> grid = new ArrayList<>();
        grid.add("12,5,9");
        grid.add("3,15,2");
        grid.add("8,1,10");
        longestConstrainedPathNSteps l = new longestConstrainedPathNSteps();
        int r = l.longestConstrainedPath(grid, 3);
        System.out.println("Longest Path Length: " + r); // Correctly prints 6
    }
}
