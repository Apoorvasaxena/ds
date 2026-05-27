package org.example;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReplaceWords {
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
    public ReplaceWords(){
        this.root = new TrieNode();
    }
    public String replaceWords(List<String> dictionary, String sentence) {
       createTrie(dictionary);
       StringBuilder res = new StringBuilder();
       for (String s:sentence.split(" ")){
           res.append(searchTrie(root,s)).append(" ");
       }
        return res.substring(0, res.length()-1);
    }

    private void createTrie(List<String> dictionary) {
        TrieNode curr = root;
        for(String word : dictionary){
           for(Character c : word.toCharArray()){
               if(!curr.children.containsKey(c)){
                   TrieNode child = new TrieNode();
                   curr.children.put(c,child);
               }
               curr = curr.children.get(c);
           }
           curr.isWord =  true;
           curr = root;
        }
    }
    private String searchTrie(TrieNode root, String word) {
             TrieNode curr = root;
             StringBuilder prefix = new StringBuilder();
            for(Character c : word.toCharArray()){
                if(curr.children.containsKey(c)){
                    if(curr.children.get(c).isWord){
                        prefix.append(c);
                        return prefix.toString();
                    }
                    prefix.append(c);
                }else {
                    return word;
                }
                curr = curr.children.get(c);
            }
            return prefix.toString();
        }

    public static void main(String[] args) {
        ReplaceWords replaceWord = new ReplaceWords();
        List<String> dic = List.of("bat","cat","rat","rattle");
        System.out.println(replaceWord.replaceWords(dic,"the cattle was rattled by the battery"));
    }
    }

