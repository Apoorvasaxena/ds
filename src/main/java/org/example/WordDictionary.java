package org.example;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WordDictionary {
    class TrieNode {
        Character ch;
        Map<Character, TrieNode> children;
        boolean isWord;

        public TrieNode() {
            children = new HashMap<>();
            isWord = false;
        }
    }
   TrieNode root;
    public WordDictionary() {
        this.root = new TrieNode();

    }

    public void addWord(String word) {
        TrieNode curr = root;
        char[] c = word.toCharArray();
        for(int i = c.length-1;i>0;i--){
            if(!curr.children.containsKey(c[i])){
                TrieNode child = new TrieNode();
                child.ch = c[i];
                curr.children.put(c[i], child);
            }
            curr = curr.children.get(c[i]);
        }
        curr.isWord = true;

    }

    public boolean search(String word) {
    TrieNode curr = root;
   return searchInTrie(word,curr);


    }
    public boolean searchInTrie(String word, TrieNode curr){
        char[] c = word.toCharArray();
        for(int i = 0;i<c.length;i++){
            if(!curr.children.containsKey(c[i])){
                if(c[i] == '.'){
                    for(TrieNode child : curr.children.values()){
                        if(searchInTrie(word.substring(i+1),child)){
                            return true;
                        }
                    }
                }
                return false;
            }
            curr = curr.children.get(c[i]);
        }
        return false;
    }
}
