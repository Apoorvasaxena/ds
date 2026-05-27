package org.example;

import java.util.ArrayList;

public class MaxGap
{
    public int maximumGap(int[] nums) {
        int res = 0;
        if(nums.length<2){
            return 0;
        }
        ArrayList<Integer> list = new ArrayList<>();
        for(int i = 0;i<nums.length;i++){
            list.add(nums[i],nums[i]);
        }
        for(int i = 0;i<list.size();i++){
            if(list.get(i)!=null){
                int first = list.get(i);
                int second = list.get(findSecond(i+1,list));
                res = Math.max(res,second-first);
            }
        }
        return res;
    }

    private int findSecond(int i, ArrayList<Integer> list) {
        if(i>=list.size()){
            return 0;
        }
        while(list.get(i)==null){
            i++;
        }
        return i;
    }

    public static void main(String[] args) {

    }
}
