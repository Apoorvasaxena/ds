package latest;

import java.util.LinkedList;
import java.util.Queue;

/**
 * ou are given an M * N city grid where:0 represents an empty street.
 * 1 represents an obstacle/building you cannot pass through.
 * P represents a passenger requesting a ride.
 * T represents an available taxi.
 * You need to find the shortest distance from the passenger P to their closest available taxi T.
 * You can only move 4-directionally through empty street cells (0) and taxi cells (T)
 * */
public class ShortestDistanceToTaxi {
    int length = 0;
    int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public int findClosestTaxi(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        boolean foundPassenger = false;

        Queue<int[]> queue = new LinkedList<>(); // Stores: {row, col, current_distance}
        boolean[][] visited = new boolean[rows][cols];
        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < cols; j++) {

                if (grid[i][j] == 'P') {

                    queue.offer(new int[]{i, j});
                    foundPassenger = true;
                    break;
                }
            }
        }
            if(!foundPassenger) return -1;
            while (!queue.isEmpty()) {
                // 1. Snapshot the current size of the queue
                int layerSize = queue.size();

                // 2. Process EVERY cell that belongs to the current distance layer
                for (int k = 0; k < layerSize; k++) {
                    int[] curr = queue.poll();
                    int r = curr[0];
                    int c = curr[1];

                    // Skip if already visited to prevent duplicate path processing
                    if (visited[r][c]) continue;
                    visited[r][c] = true;

                    // Your goal condition (Checking for T1, T2, etc.)
                    if (grid[r][c] != '0' && grid[r][c] != '1' && grid[r][c] != 'P') {
                        return length;
                    }

                    // Push neighbors
                    for (int[] dir : directions) {
                        int newR = r + dir[0];
                        int newC = c + dir[1];

                        // Boundary and obstacle check
                        if (newR >= 0 && newR < rows && newC >= 0 && newC < cols) {
                            if (!visited[newR][newC] && grid[newR][newC] != '1') {
                                queue.offer(new int[]{newR, newC});
                            }
                        }
                    }
                    // 3. Increment length ONLY after the entire layer of equal distance is cleared
                    length++;
                }
            }
            return -1;
        }

    public static void main(String[] args) {
        ShortestDistanceToTaxi s = new ShortestDistanceToTaxi();

    }
    }

