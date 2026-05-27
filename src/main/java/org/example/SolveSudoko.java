package org.example;

import java.util.HashSet;

public class SolveSudoko {
    char[][]board;
    public void solveSudoku(char[][] board) {
        this.board = board;
        if(board ==null){
            return;
        }
        
        solve(board,0,0,new HashSet<Character>(), new HashSet<Character>());
    }

    private void solve(char[][] board, int num, int row, HashSet<Character> rSet, HashSet<Character> cSet) {
        if(num>9||row>board.length){
            return;
        }
        for(int i =0;i<9;i++){
            if(board[row][i]!='.'){
                cSet.add(board[i][row]);
            }
        }
        for(int i =0;i<9;i++){
            if(board[i][row]!='.'){
                rSet.add(board[row][i]);
            }
        }
        for(int col = 0;col<9;col++){
            if(rSet.contains(num) || cSet.contains(num)|| existsInSmallerSquare(row,col,num) || board[row][col]!='.'){
                continue;
            }
            board[row][col] = (char) (num - 'a');
            rSet.add((char) (num - 'a'));
            cSet.add((char) (num - 'a'));
            solve(board,num+1,row+1,rSet,cSet);

            board[row][col] = '.';
            rSet.remove((char) (num - 'a'));
            cSet.remove((char) (num - 'a'));
        }
    }

    private boolean existsInSmallerSquare(int row, int col, int num) {
        for(int i = row; i<Math.min(i+4 , board.length);i++){
            for(int j = col; j<Math.min(j+4 , board[0].length);j++){
                if(board[i][j]==num){
                    return true;
                }
            }
        }
        return false;
    }
}
