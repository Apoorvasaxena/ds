package org.example;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TrieNode {
    Character val;
    Map<Character,TrieNode> children;
    boolean isLeaf;

    public TrieNode(){
        children = new HashMap<>();
        isLeaf = false;
    }

}
