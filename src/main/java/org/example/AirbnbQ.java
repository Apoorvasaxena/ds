package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AirbnbQ {
    //insert(String key, int val)
    //sum(String key, List<String> keys)
    //int get(String key)
    Map<String, Integer> keyValue = new HashMap<>();
    Map<String, List<String>> childMappingMap = new HashMap<>();

    public void insert(String key, int val){
        int delta = 0;
        if(childMappingMap.containsKey(key)){
            delta = val - keyValue.getOrDefault(key,0);
            updateDeps(key,delta);
        }
        keyValue.put(key, val);

    }
    public void sum(String key, List<String> parents){
        int sum = 0;
        for(String s : parents){
            sum+= keyValue.getOrDefault(s,0);
            List<String> childs =  childMappingMap.getOrDefault(s, new ArrayList<>());
            childs.add(key);
            childMappingMap.put(s,childs);
        }
        keyValue.put(key,sum);
    }
    private void updateDeps(String key, int delta){
        for(String c : childMappingMap.get(key)){
            keyValue.put(c,keyValue.getOrDefault(c,0) + delta);
        }
    }

    public int get(String key){
        if(keyValue.containsKey(key)){
            return keyValue.get(key);
        }
        return -1;
    }

    public static void main(String[] args) {
        AirbnbQ airbnbQ = new AirbnbQ();
        airbnbQ.insert("A",10);
        airbnbQ.insert("B",20);
        airbnbQ.sum("C",List.of("A","B","B"));
        System.out.println(airbnbQ.get("C")); //50
        airbnbQ.insert("B",40);
        System.out.println(airbnbQ.get("C"));//90
        airbnbQ.sum("D",List.of("B","B","E"));
        System.out.println(airbnbQ.get("D"));//80
        airbnbQ.insert("E",40);
        System.out.println(airbnbQ.get("D"));//120
        System.out.println(airbnbQ.get("C"));//90
        airbnbQ.insert("B",30);
        System.out.println(airbnbQ.get("D"));//100
        System.out.println(airbnbQ.get("C"));//70
        airbnbQ.sum("F",List.of("C","E"));
        System.out.println(airbnbQ.get("F"));//140
        airbnbQ.insert("B",20);
        System.out.println(airbnbQ.get("D"));
        System.out.println(airbnbQ.get("C"));
        System.out.println(airbnbQ.get("F"));
        //B: C,C
    }
}
