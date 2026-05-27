package org.example;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CombinationSum {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        for(int i : candidates){
            set.add(i);
        }
        for(int i = 0;i<candidates.length;i++){
            List<Integer> l = new ArrayList<>();
            int num = candidates[i];
            if(num==target){
                l.add(num);
                continue;
            }
            while(num<=target){
                if(target/num == 0){
                    int temp = num;
                    while (temp>1){
                        l.add(candidates[i]);
                        temp = temp/candidates[i];
                    }
                }
                if(set.contains(target - num)){
                    int temp = num;
                    while (temp>1){
                        l.add(candidates[i]);
                        temp = temp/candidates[i];
                    }
                    l.add(target-num);
                }
                num = num*candidates[i];
            }
            if(!l.isEmpty()){
                res.add(l);
            }

        }
        return res;
    }

    public static void main(String[] args) {
        CombinationSum cs = new CombinationSum();
        int[] c = {2,3,5};
        cs.combinationSum(c,8);
    }
}
