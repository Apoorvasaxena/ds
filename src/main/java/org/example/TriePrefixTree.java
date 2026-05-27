package org.example;

public class TriePrefixTree {
    TrieNode root;

    public TriePrefixTree(){
        this.root = new TrieNode();
    }
    public void insert(String word){
        TrieNode curr = root;
        for(Character c: word.toCharArray()){
            if(!curr.children.containsKey(c)){
                curr.children.put(c, new TrieNode());
                curr.children.get(c).val = c;
            }
            curr = curr.children.get(c);
        }
        curr.isLeaf = true;
    }
    public boolean search(String word){
        TrieNode curr = root;
        for(Character c: word.toCharArray()){
            if(!curr.children.containsKey(c)){
                return false;
            }
            curr = curr.children.get(c);
        }
        return curr.isLeaf;
    }

    public boolean startsWith(String prefix){
        TrieNode curr = root;
        for(Character c: prefix.toCharArray()){
            if(!curr.children.containsKey(c)){
                return false;
            }
            curr.children.values();
            curr = curr.children.get(c);
        }
        return !curr.isLeaf;
    }
}
