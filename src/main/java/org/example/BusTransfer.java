package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BusTransfer {
    Map<String,Integer> map = new HashMap<>();
    String[] split;
    static class BusStop{
        int num;
        String stop;
    }
    public void formTransferData(String busStops, List<BusStop> buses){

        split = busStops.split("-");
        for(BusStop bus: buses){
            map.put(bus.stop,map.getOrDefault(bus,0)+1);
        }
    }
    //A-B-C-D-E, C
    //D:1,
    public int findNearest(String stop){
        int stops = 0;
        for(int i = 0;i<split.length;i++){
            if(split[i].equals(stop)){
                if(stops==i){
                    stops = -1;
                }
                break;
            }
            if(map.containsKey(stop)){
                stops=0;
            }else {
                stops++;
            }
        }
        return stops;
    }

    public static void main(String[] args) {
        BusTransfer bs = new BusTransfer();
        BusStop b = new BusStop();
        b.stop = "D";
        b.num = 1;
        List<BusStop> list = new ArrayList<>();
        list.add(b);
        bs.formTransferData("A-B-C-D-E-F", list);
        System.out.println(bs.findNearest("D"));
    }
}
