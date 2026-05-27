package org.example;

import java.util.*;

public class ShortestSubstring {

    public String[] shortestSubstrings(String[] arr) {
        List<Set<String>> list = new ArrayList<>();
        String[] res = new String[arr.length];
        for(String s : arr){
            Set<String> set = new HashSet<>();
            findAllPer(set,s);
            list.add(set);
        }
        for(int i = 0;i<list.size();i++){
            boolean remove = false;
            Iterator<String> iterator = list.get(i).iterator();
            while (iterator.hasNext()){
                for(int j = i+1; j<list.size();j++){
                    if(list.get(j).contains(iterator.next())){
                        remove = true;
                        list.get(j).remove(iterator.next());
                    }
                }
               if(remove){
                   iterator.remove();
               }
            }
        }
        for(int i = 0;i<list.size();i++){
            if(list.get(i)!=null && !list.get(i).isEmpty()){
                List<String> set = new ArrayList<>(list.get(i).stream().toList());
                Collections.sort(set);
                res[i] = set.get(0);
            }else{
                res[i] = "";
            }
        }
    return res;
    }

    private void findAllPer(Set<String> set, String s) {
        for(int i = 0;i<s.length();i++){
            for(int j = i+1;j<=s.length();j++){
                set.add(s.substring(i,j));
            }
        }
    }

    public static void main(String[] args) {
        ShortestSubstring shortestSubstring = new ShortestSubstring();
        String[] s =  {"cab","ad","bad","c"};
        shortestSubstring.shortestSubstrings(s);
    }
}
