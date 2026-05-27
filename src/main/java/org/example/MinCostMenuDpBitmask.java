package org.example;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/**Time complexity - same as previous DP solution - O(2^m⋅n)
 *
 * The dp array stores  O(2^m) subsets
 * The itemToBit map stores m items → O(m)
 * Other temporary variables and bitwise operations use O(1) space.
 * space -> O(2^m)
 *
 * This solution performs better in avg time as it doesnt incur recursive call and set op
 * */

public class MinCostMenuDpBitmask {
    static class MenuItem {
        double price;
        int bitmask; // Encoded menu items using a bitmask

        MenuItem(double price, int bitmask) {
            this.price = price;
            this.bitmask = bitmask;
        }
    }

    public static double findMinCost(List<MenuItem> menu, int m, int orderMask) {
        // DP array to store minimum cost for each combination of items
        double[] dp = new double[1 << m]; // DP array for all subsets of items
        Arrays.fill(dp, Double.MAX_VALUE);
        dp[0] = 0; // No items needed → cost is 0

        for (int mask = 0; mask < dp.length; mask++) { // Iterate over all subsets of items
            if (dp[mask] == Double.MAX_VALUE) continue; // Skip unreachable states

            for (MenuItem menuItem : menu) {
                // Check if we can add the current menu item to the mask
                int newMask = mask | menuItem.bitmask; // Combine current mask with the item bitmask
                dp[newMask] = Math.min(dp[newMask], dp[mask] + menuItem.price);
            }
        }

        // Find the cheapest cost that covers at least `orderMask`
        double minCost = Double.MAX_VALUE;
        for (int i = 0;i<dp.length;i++) {
            if (((int)dp[i] & orderMask) == orderMask) { // Ensure all required items are present
                minCost = Math.min(minCost, dp[i]);
            }
        }

        return dp[orderMask] == Double.MAX_VALUE ? -1 : dp[orderMask];
    }

    public static void main(String[] args) {
        // Map each food item to a unique bit position
        Map<String, Integer> itemToBit = new HashMap<>();
        String[] itemNames = {"apple", "pizza", "pasta", "burger", "tesla"}; // Assume unique items
        for (int i = 0; i < itemNames.length; i++) {
            itemToBit.put(itemNames[i], 1 << i);
        }

        // Encode menu using bitmask representation
        List<MenuItem> menu = Arrays.asList(
                new MenuItem(1.0, itemToBit.get("pizza")),                  // pizza -> 010
                new MenuItem(9.0, itemToBit.get("pasta")),                  // pasta -> 100
                new MenuItem(4.0, itemToBit.get("apple")),
                new MenuItem(3.0, itemToBit.get("tesla") | itemToBit.get("apple")),  // tesla + apple -> 110
                new MenuItem(11.0, itemToBit.get("burger")),                 // burger -> 001
                new MenuItem(15.0, itemToBit.get("burger") | itemToBit.get("pizza") | itemToBit.get("pasta"))  // burger + pizza + pasta -> 111
        );

        // Encode order as a bitmask (this represents the items the customer needs to order)
        int orderMask = itemToBit.get("apple") | itemToBit.get("pasta") | itemToBit.get("pizza"); // apple + pasta + pizza -> 111

        // Call the function to find the minimum cost
        double minCost = findMinCost(menu, itemNames.length, orderMask);
        System.out.println("Minimum Cost: " + minCost);
    }
}
