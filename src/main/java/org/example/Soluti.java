//package org.example;
//
//import java.util.Arrays;
//import java.util.HashMap;
//import java.util.Map;
//
//public class Soluti {
//    int maxProfit = Integer.MIN_VALUE;
//    int[]nums;
//    public int deleteAndEarn(int[] nums) {
//        this.nums = nums;
//        Arrays.sort(this.nums);
//        Map<Integer,Integer> map = new HashMap<Integer,Integer>();
//        for(int n:nums){
//            if(map.containsKey(n)){
//                map.put(n,map.get(n)+1);
//            }else{
//                map.put(n,1);
//            }
//        }
//        return recurse(map,0,0);
//    }
//    private int recurse(Map<Integer,Integer> map, int cost, int idx){
//        if(map.isEmpty()){
//            return 0;
//        }
//        if(!map.containsKey(nums[idx])){
//            return 0;
//        }
//        for(int i = idx;i<nums.length;i = i+map.get(nums[i])){
//            int key = nums[i];
//            int value = map.get(key);
//            cost+= value * key;
//            maxProfit = Math.max(maxProfit,cost);
//            Map.Entry<Integer,Integer> lower = map.remove(key-1);
//            Entry higer = map.remove(key+1);
//            Entry curr = map.remove(key);
//            recurse(map,cost, i+value);
//            map.put(lower);
//            map.put(higher);
//            map.put(curr);
//            cost-= value * key;
//        }
//        return maxProduct;
//    }
//}
