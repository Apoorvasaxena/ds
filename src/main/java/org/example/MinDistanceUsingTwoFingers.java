package org.example;

import java.util.HashMap;
import java.util.Map;

public class MinDistanceUsingTwoFingers {
    public int minimumDistance(String word) {
        // maxSavingsIfLeftFingerAt[letter] = maximum distance saved if left finger is positioned at this letter
        int[] maxSavingsIfLeftFingerAt = new int[26];

        int totalSingleFingerDistance = 0;  // Total distance if only right finger did all typing
        int bestSavingsFound = 0;           // Maximum distance we can save using two fingers optimally

        // Process each consecutive pair of characters
        for (int i = 0; i < word.length() - 1; i++) {
            int currentPosition = word.charAt(i) - 'A';
            int nextPosition = word.charAt(i + 1) - 'A';
            int rightFingerDistance = manhattanDistance(currentPosition, nextPosition);

            // Accumulate the distance as if right finger moves to every character
            totalSingleFingerDistance += rightFingerDistance;

            // Calculate the best savings if we use the left finger for this transition
            int bestSavingsForThisTransition = 0;

            // Try all possible positions where left finger could currently be
            for (int leftFingerPosition = 0; leftFingerPosition < 26; leftFingerPosition++) {
                int leftFingerDistance = manhattanDistance(leftFingerPosition, nextPosition);

                // Savings = (right finger distance we avoid) - (left finger distance we pay)
                //           + (any savings we already accumulated when left was at this position)
                int distanceSaved = rightFingerDistance - leftFingerDistance;
                int totalSavings = maxSavingsIfLeftFingerAt[leftFingerPosition] + distanceSaved;

                bestSavingsForThisTransition = Math.max(bestSavingsForThisTransition, totalSavings);
            }

            // Update: right finger just moved to currentPosition, so it could become the "stationary" left finger
            maxSavingsIfLeftFingerAt[currentPosition] = Math.max(
                    maxSavingsIfLeftFingerAt[currentPosition],
                    bestSavingsForThisTransition
            );

            bestSavingsFound = Math.max(bestSavingsFound, maxSavingsIfLeftFingerAt[currentPosition]);
        }

        // Total minimum distance = single finger distance - best savings from using two fingers
        return totalSingleFingerDistance - bestSavingsFound;
    }

    /**
     * Calculate Manhattan distance between two letters on a 6-column QWERTY-style keyboard
     * @param letterA Index of first letter (0-25 for A-Z)
     * @param letterB Index of second letter (0-25 for A-Z)
     * @return Manhattan distance between the two positions
     */
    private int manhattanDistance(int letterA, int letterB) {
        int rowA = letterA / 6;
        int colA = letterA % 6;
        int rowB = letterB / 6;
        int colB = letterB % 6;

        return Math.abs(rowA - rowB) + Math.abs(colA - colB);
    }

    public static void main(String[] args) {
        MinDistanceUsingTwoFingers m = new MinDistanceUsingTwoFingers();
       int x =  m.minimumDistance("HAPPY");
        System.out.println(x);
    }
}
