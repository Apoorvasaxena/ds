package org.example;

import java.util.HashMap;
import java.util.Map;

public class MinNumFrogCroaking {
    public int minNumberOfFrogs(String croakOfFrogs) {
        HashMap<Character,Integer> freqMap = new HashMap<>();

        for(Character c : croakOfFrogs.toCharArray()){
            freqMap.putIfAbsent(c,0);
            freqMap.put(c,freqMap.get(c)+1);
        }
        int base = freqMap.get(croakOfFrogs.charAt(0));
        for(Map.Entry<Character, Integer> c : freqMap.entrySet()){
           if(c.getValue()!=base){
               return -1;
           }
        }
        return base;
    }

    public static void main(String[] args) {

    }
}
