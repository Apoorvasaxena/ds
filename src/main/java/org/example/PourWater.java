package org.example;

public class PourWater {
    public int[] pourWater(int[] heights, int volume, int k) {

        while (volume>0){
            volume = distributeDrop(heights,volume,k, k-1, true);
            if(volume>0){
                volume =  distributeDrop(heights,volume,k,k+1,false);
            }
            if(volume>0){
                heights[k] = heights[k]+1;
                volume--;
            }
        }
        return heights;
    }

    private int distributeDrop(int[] heights, int volume, int k, int j, boolean isNegative) {

        while(j>=0 && j<heights.length && heights[j]<=heights[k] && volume>0){

            int diff = (heights[k]-heights[j]);
            if(diff>volume){
                diff =volume;
                volume = 0;

            }else {
                volume = volume - diff;
            }
            heights[j] = heights[j] + diff;
            k = j;
            if(isNegative){
                j--;
            }else {
                j++;
            }

        }
        return volume;
    }

    public static void main(String[] args) {
        PourWater pourWater = new PourWater();
        int[] heights = {1,2,3,4,3,2,1,2,3,4,3,2,1};
        pourWater.pourWater(heights,10,2);
    }
}
