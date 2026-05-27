package org.example;

public class PrintTerrain {
/***
 * TC: O(maxHeight⋅n) => coming from
 * for (int j = 0; j < heights.length; j++) {
 *             for (int i = 0; i < heights[j]; i++) {
 *                 mat[maxHeight - i][j] = '+';
 *             }
 *}
 * SC: O(maxHeight⋅n)
 * . char[][] mat
 * Stores (maxHeight + 2) × n characters → O(maxHeight * n) space.
 * 2. StringBuilder sb
 * Stores the output O(maxHeight * n) characters → O(maxHeight * n) space.
 * 3. Other Variables
 * maxHeight, heights[], and loop variables take O(1) space.
 *
 */
    public static String printTerrain(int[] heights){
        int maxHeight = 0;
        for (int h : heights) {
            maxHeight = Math.max(maxHeight, h);
        }

        char[][] mat = new char[maxHeight + 2][heights.length];

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < heights.length; j++) {
                mat[i][j] = ' ';
            }
        }

        for (int j = 0; j < heights.length; j++) {
            for (int i = 0; i < heights[j]; i++) {
                mat[maxHeight - i][j] = '+';
            }
        }

        for (int j = 0; j < heights.length; j++) {
            mat[maxHeight + 1][j] = '+'; // Base layer
        }

        StringBuilder sb = new StringBuilder();
        for (char[] row : mat) {
            for (char c : row) {
                sb.append(c);
            }
            sb.append('\n');
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        int[] i = {5,4,3,2,1,3,4,0,3,4};
        System.out.println(PrintTerrain.printTerrain(i));
    }
}
