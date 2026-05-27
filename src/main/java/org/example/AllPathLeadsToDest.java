package org.example;

import java.util.*;

public class AllPathLeadsToDest {
    Map<Integer, List<Integer>> graph = new HashMap<>();
    public boolean leadsToDestination(int n, int[][] edges, int source, int destination) {
    for(int edge[] : edges){
        int a = edge[0]; int b = edge[1];
        if(graph.containsKey(a)){
            graph.put(a, graph.get(a)).add(b);
        }else{
           List<Integer> l = new ArrayList<>();
           l.add(b);
            graph.put(a,l);
        }
    }
    if(graph.containsKey(destination)){
        return false;
    }
    if(dfs(graph,source,destination,new HashSet<>())){
        return true;
    }

    return false;
    }

    private boolean dfs(Map<Integer, List<Integer>> graph, int currNode, int destination, HashSet<Integer> visited) {
        if(currNode==destination){
            return true;
        }
        if(!visited.contains(currNode)){
            visited.add(currNode);
            if (graph.containsKey(currNode)) {
                for(int i : graph.get(currNode)){
                    if(dfs(graph,i,destination,visited)){
                        return true;
                    }
                }
            }else if(currNode == destination){
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        //n = 3, edges = [[0,1],[0,2]], source = 0, destination = 2
        AllPathLeadsToDest allPathLeadsToDest = new AllPathLeadsToDest();
        int[][] edges = new int[2][2];
        int []edge = {0,1};
        int[] edge2 = {0,2};
        edges[0] = edge;
        edges[1] = edge2;
        System.out.println(allPathLeadsToDest.leadsToDestination(3,edges,0,2));
    }
}
