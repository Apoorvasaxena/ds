package org.example;

public class SearchMatrixII {
    int nRow;
    int nCol;
    public boolean searchMatrix(int[][] matrix, int target) {
        this.nRow = matrix.length;
        this.nCol = matrix[0].length;
        int midR = (nRow- 1)/2;
        int midC = (nCol-1)/2;

        return dNc(matrix,midR,midC,target);
    }

    private boolean dNc(int[][] matrix, int midR, int midC, int target) {
        if(midR<0 || midR>=nRow || midC<0 || midC>=nCol){
            return false;
        }
        if(matrix[midR][midC] == target){
            return true;
        }
        if(target > matrix[midR][midC]){
            dNc(matrix,midR+1,midC,target);
            dNc(matrix,midR,midC+1,target);
        }else {
            dNc(matrix,midR-1,midC,target);
            dNc(matrix,midR,midC-1,target);
        }

        return false;
    }

    public static void main(String[] args) {
        int[][] mat = {{1,4,7,11,15},{2,5,8,12,19},{3,6,9,16,22},{10,13,14,17,24}, {18,21,23,26,30}};
        SearchMatrixII searchMatrixII = new SearchMatrixII();
        searchMatrixII.searchMatrix(mat,22);
    }
}
