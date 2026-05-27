package org.example;

public class MaxAbsSumSubArray {

    public int maxAbsoluteSum(int[] nums) {
        int res = Integer.MIN_VALUE;
        int sum = Integer.MIN_VALUE;
        for(int i = 0;i<nums.length-1;i++){
            if(sum<nums[i]){
                sum+= nums[i];
            }else {
                res = Math.max(Math.abs(sum),res);
                sum=Integer.MIN_VALUE;
            }
        }
        return res;
    }
}
