package latest;

import java.util.PriorityQueue;

/***
 * The Goal: You are given an $m \times n$ grid representing a city map.
 * The grid contains:0 representing an empty street cell.
 * 1 representing a building/obstacle (impassable).
 * T representing a stationary, available Taxi
 * .P representing a Passenger who needs a ride.
 * The Core Constraint: This city has unique traffic rules. Certain intersections are labeled as "High-Congestion Zones."
 * If a taxi enters a congestion zone, its speed drops significantly, counting as a cost of 2 steps/time units to pass
 * through instead of the standard 1 step for a clear street cell.Objective: Find the absolute minimum travel time/distance
 * for any available taxi to reach the passenger. If the passenger cannot be reached by any taxi, return -1.
 *
 *
 */

public class DistanceToTaxiWithCongestionZone {
    public int shortestDistanceToTaxi(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int startRow = -1, startCol = -1;

        // Find the passenger first (Your initialization step)
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 'P') {
                    startRow = i;
                    startCol = j;
                    break;
                }
            }
        }

        // PriorityQueue stores elements as: [row, col, current_accumulated_time]
        // It always puts the node with the lowest time at the front (Min-Heap)
        PriorityQueue<int[]> q = new PriorityQueue<>((a, b) -> a[2] - b[2]);

        // Start at passenger with 0 accumulated time
        q.offer(new int[]{startRow, startCol, 0});

        boolean[][] visited = new boolean[rows][cols];
        int[][] directions = {{-1,0}, {1,0}, {0,-1}, {0,1}};

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];
            int currentCost = curr[2]; // This replaces your global "step" variable!

            // 1. If we hit a taxi, because this is a PriorityQueue,
            // it is mathematically guaranteed to be the lowest time cost possible.
            if (grid[r][c] == 'T') {
                return currentCost;
            }

            if (visited[r][c]) continue;
            visited[r][c] = true;

            for (int[] d : directions) {
                int newR = r + d[0];
                int newC = c + d[1];

                // Boundary & Obstacle Check (Matches your logic)
                if (newR >= 0 && newR < rows && newR < cols && newC >= 0 && grid[newR][newC] != '1' && !visited[newR][newC]) {

                    // Determine the weight/cost to step into this new neighbor
                    int stepCost = 1;
                    if (grid[newR][newC] == 'X') {
                        stepCost = 2; // High-congestion costs double time
                    }

                    // Push neighbor with its own custom historical cost attached
                    q.offer(new int[]{newR, newC, currentCost + stepCost});
                }
            }
        }

        return -1; // Passenger cannot be reached by any taxi
    }
}
