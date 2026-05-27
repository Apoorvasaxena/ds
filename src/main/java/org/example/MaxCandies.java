package org.example;

import java.util.Arrays;

public class MaxCandies {
    public int maximumCandies(int[] candies, long k) {
        if(candies.length<k){
            return 0;
        }
        Arrays.sort(candies);
        if(candies.length==k){
            return candies[0];
        }
        int idx = (int) (candies.length-k-1);
        return candies[idx];
    }
}
