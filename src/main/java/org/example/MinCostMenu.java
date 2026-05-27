package org.example;

import java.util.*;
/**
 *SOlved with this and further optimization with Dp+Bitmasking
 * Both solution assumes : there will be unique items in the order
 *
 *
 * Time complexity : if there are `m` unique items in the menu total subsets can be Pow(2.m)
 * the recurisve stack runs for each item in the menu -> n
 * sorting since happens only for each unique set doesnt dominate the TC
 * so total =>O(2^m⋅n)
 *
 * space -> memoization takes O(2^m) space; O(m) from recursion stack depth
 * the rest `newRemainingItems` is covered in memo spce and generateKey dosent contribute since sorting is dosent for each unique set
 */

public class MinCostMenu {

    static class MenuItem {
            double price;
            Set<String> items;

            MenuItem(double price, String... items) {
                this.price = price;
                this.items = new HashSet<>(Arrays.asList(items));
            }
        }

        public static double findMinCost(List<MenuItem> menu, Set<String> order) {
            return findMinCostHelper(menu, order, new HashMap<>());
        }

    private static double findMinCostHelper(List<MenuItem> menu, Set<String> remainingItems, Map<String, Double> memo) {
        if (remainingItems.isEmpty()) return 0.0;  // Base case: No items left to buy

        String key = generateKey(remainingItems); // Convert set to sorted string for stable memoization
        if (memo.containsKey(key)) return memo.get(key);

        double minCost = Double.MAX_VALUE;
        boolean foundValidOption = false;

        for (MenuItem menuItem : menu) {
            if (!Collections.disjoint(menuItem.items, remainingItems)) {  // Ensure it contributes
                Set<String> newRemainingItems = new HashSet<>(remainingItems);
                newRemainingItems.removeAll(menuItem.items); // Remove covered items

                double cost = menuItem.price + findMinCostHelper(menu, newRemainingItems, memo);
                minCost = Math.min(minCost, cost);
                foundValidOption = true;
            }
        }

        if (!foundValidOption) return Double.MAX_VALUE;  // Prevent infinite loops

        memo.put(key, minCost);
        return minCost;
    }

    private static String generateKey(Set<String> items) {
        List<String> sortedItems = new ArrayList<>(items);
        Collections.sort(sortedItems);
        return String.join(",", sortedItems);
    }


    public static void main(String[] args) {
//            List<MenuItem> menu = Arrays.asList(
//                    new MenuItem(2.0, "pizza","apple"),
//                    new MenuItem(1.0, "pizza","beer"),
//                    new MenuItem(9.0, "pasta"),
//                    new MenuItem(3.0, "pizza", "pasta"),
//                    new MenuItem(11.0, "burger"),
//                    new MenuItem(10.0, "burger", "pizza", "pasta")
//            );
        List<MenuItem> menu = Arrays.asList(
                new MenuItem(1.0, "pizza"),                  // pizza -> 010
                new MenuItem(9.0, "pasta"),                  // pasta -> 100
                new MenuItem(3.0, "tesla", "apple"),  // pizza, pasta -> 110
                new MenuItem(11.0, "burger"),                 // burger -> 001
                new MenuItem(15.0, "burger" ,"pizza","pasta"));

        List<String> order = Arrays.asList("apple", "pasta","pizza");
            Set<String> orders = new HashSet<>(order);
            double minCost = findMinCost(menu, orders);
            System.out.println("Minimum Cost: " + minCost);
        }
    }

