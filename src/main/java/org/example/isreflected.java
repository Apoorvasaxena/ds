package org.example;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class isreflected {
    public boolean isReflected(int[][] points) {
        int xmAx = Integer.MIN_VALUE;
        int xMin = Integer.MAX_VALUE;
        int sum = 0;
        Set<List<Integer>> set = new HashSet<>();

        for (int[] row : points) {
            List<Integer> rowList = new ArrayList<>();
            for(int i = 0;i<row.length;i++){
                rowList.add(row[i]);
                xmAx = Math.max(xmAx,row[0]);
                xMin = Math.min(xMin,row[0]);
            }
            set.add(rowList);
        }
        sum = xmAx+xMin;
        for(int row[]: points){
            int x = sum - row[0];
            int y = row[1];
            if(!set.contains(List.of(x,y))){
                return false;
            }
        }
        return true;
    }
}
