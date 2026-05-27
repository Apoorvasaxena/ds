package latest;

import java.util.*;
/***
 * Extrapolation of Shorted Distane to taxi
 * You are designing the backend routing engine for a ride-sharing app in a massive city grid (M * N).
 * There is 1 Passenger (P) who is standing completely still at their street corner waiting for a ride.
 * There are thousands of Taxis (T) driving around the grid simultaneously.
 * Every time a taxi moves to a new cell or logs off the app, it sends a live telemetry update stream to your server.
 * The Operational QueriesYour server must support two operations in real-time:updateTaxiLocation(taxiId, oldRow, oldCol, newRow, newCol):
 * Called every time a taxi moves.getClosestTaxiDistance(): Called by the passenger's phone app to show them how many minutes away their ride is.
 */

public class DynamicTaxiRouter {
    private int[][] distanceMap;
    private int rows, cols;

    // Objects tracking the live streaming state of the fleet
    private static class Taxi {
        String id;
        int r, c;
        int distance;

        Taxi(String id, int r, int c, int distance) {
            this.id = id;
            this.r = r;
            this.c = c;
            this.distance = distance;
        }
    }

    // TreeSet keeps taxis sorted by distance. Tie-break by taxi ID to avoid duplicates.
    private TreeSet<Taxi> sortedTaxis = new TreeSet<>((a, b) -> {
        if (a.distance != b.distance) return Integer.compare(a.distance, b.distance);
        return a.id.compareTo(b.id);
    });

    private Map<String, Taxi> liveTaxiRegistry = new HashMap<>();

    // 1. Initial System Boot: Run YOUR comprehensive BFS from the single Passenger
    public void initializeDistanceMap(char[][] grid) {
        this.rows = grid.length;
        this.cols = grid[0].length;
        this.distanceMap = new int[rows][cols];

        // Fill distance map with -1 (unreachable) initially
        for (int[] row : distanceMap) Arrays.fill(row, -1);

        Queue<int[]> queue = new LinkedList<>();
        boolean[][] visited = new boolean[rows][cols];

        // Find Passenger
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 'P') {
                    queue.offer(new int[]{i, j});
                    visited[i][j] = true;
                    break;
                }
            }
        }

        int length = 0;
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        // Run full BFS layer-by-layer to map the entire city
        while (!queue.isEmpty()) {
            int layerSize = queue.size();
            for (int k = 0; k < layerSize; k++) {
                int[] curr = queue.poll();
                int r = curr[0];
                int c = curr[1];

                distanceMap[r][c] = length;

                for (int[] dir : directions) {
                    int newR = r + dir[0];
                    int newC = c + dir[1];

                    if (newR >= 0 && newR < rows && newC >= 0 && newC < cols) {
                        if (!visited[newR][newC] && grid[newR][newC] != '1') {
                            visited[newR][newC] = true;
                            queue.offer(new int[]{newR, newC});
                        }
                    }
                }
            }
            length++;
        }
    }

    // 2. LIVE STREAMING OPERATION: Called every time a taxi updates its status
    public void updateTaxiLocation(String taxiId, int newR, int newC) {
        // If the taxi was already online somewhere else, wipe its old tracking state cleanly
        if (liveTaxiRegistry.containsKey(taxiId)) {
            Taxi oldState = liveTaxiRegistry.remove(taxiId);
            sortedTaxis.remove(oldState); // O(log K) removal
        }

        // Look up the precomputed distance from the passenger to this new cell in O(1)
        int distFromPassenger = distanceMap[newR][newC];

        // If the taxi moved to a cell that has a valid path to the passenger
        if (distFromPassenger != -1) {
            Taxi newState = new Taxi(taxiId, newR, newC, distFromPassenger);
            liveTaxiRegistry.put(taxiId, newState);
            sortedTaxis.add(newState); // O(log K) structured insertion
        }
    }

    public void taxiLoggedOff(String taxiId) {
        if (liveTaxiRegistry.containsKey(taxiId)) {
            Taxi state = liveTaxiRegistry.remove(taxiId);
            sortedTaxis.remove(state);
        }
    }

    // 3. LIVE STREAMING QUERY: Called by passenger app to get immediate ETA
    public int getClosestTaxiDistance() {
        if (sortedTaxis.isEmpty()) {
            return -1; // No taxis currently online or reachable
        }
        return sortedTaxis.first().distance; // O(1) ultra-fast read operation!
    }
}