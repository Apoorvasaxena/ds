package org.example;

import java.util.HashMap;
import java.util.Map;

public class MapSum {
    class TrieNode {
        Character ch;
        Map<Character, TrieNode> children;
        int val;

        public TrieNode() {
            children = new HashMap<>();
            val = 0;
        }
    }
        TrieNode root;
        public MapSum() {
            root = new TrieNode();
        }

        public void insert(String key, int val) {
            TrieNode curr = root;
            for(Character c: key.toCharArray()){
                if(!curr.children.containsKey(c)) {
                    curr.children.put(c, new TrieNode());
                    curr.children.get(c).ch = c;
                }
                curr = curr.children.get(c);
            }
            curr.val = val;
        }

        public int sum(String prefix) {
            TrieNode curr = root;
            int sum = 0;
            for(Character c: prefix.toCharArray()){
                if(!curr.children.containsKey(c)){
                    return 0;
                }
                curr= curr.children.get(c);
            }
            sum = curr.val;
            for (TrieNode child : curr.children.values()) {
                 sum = sum + getSum(child,sum);
            }
           return sum;
        }

        public int getSum(TrieNode curr, int sum){

            for (TrieNode child : curr.children.values()) {
                if (child.val != 0) {
                    sum = sum + child.val;
                }
                return getSum(child, sum);
            }
            return sum;
        }

    public static void main(String[] args) {
        MapSum mapSum = new MapSum();
        mapSum.insert("apple",3);
        System.out.println(mapSum.sum("apple"));
        mapSum.insert("app", 2);
        System.out.println(mapSum.sum("ap"));

    }
}
