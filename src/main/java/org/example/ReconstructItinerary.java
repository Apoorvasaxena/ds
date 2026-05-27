package org.example;

import java.util.*;

public class ReconstructItinerary {
   int n ;
    Map<String, PriorityQueue<String>> graph = new HashMap<>();
    public List<String> findItinerary(List<List<String>> tickets) {
        this.n = tickets.size();

        List<String> res = new ArrayList<>();
        for(int i = 0;i<tickets.size();i++){
            if(graph.containsKey(tickets.get(i).get(0))){
                graph.put(tickets.get(i).get(0),graph.get(tickets.get(i).get(0))).add(tickets.get(i).get(1));
            }else{
                PriorityQueue pq = new PriorityQueue();
                pq.add(tickets.get(i).get(1));
                graph.put(tickets.get(i).get(0), pq);
            }

        }
        String currNode = "JFK";

        dfs(currNode,res);
        return  res;
    }

    private void dfs(String currNode, List<String> res) {
        PriorityQueue<String> nextAirports = graph.get(currNode);
        while (nextAirports != null && !nextAirports.isEmpty()) {
            dfs(nextAirports.poll(), res);
        }
        res.addFirst(currNode);
    }

    public static void main(String[] args) {
        //tickets = [["JFK","SFO"],["JFK","ATL"],["SFO","ATL"],["ATL","JFK"],["ATL","SFO"]]
        ReconstructItinerary reconstructItinerary = new ReconstructItinerary();
        List<List<String>> iti = new ArrayList<>();
        iti.add(List.of("JFK","KUL"));
        iti.add(List.of("JFK","NRT"));
        iti.add(List.of("NRT","JFK"));
        List<String>res = reconstructItinerary.findItinerary(iti);
    }
}
