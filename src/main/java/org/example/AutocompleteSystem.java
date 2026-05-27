package org.example;

import java.util.*;

public class AutocompleteSystem {
    class TrieNode {
        Character ch;
        Map<Character, TrieNode> children;
        boolean isWord;
        int times;

        public TrieNode() {
            children = new HashMap<>();
            isWord = false;
            times = 0;
        }
    }
    class StatementTimes{
        int times;
        String statement;
    }
    TrieNode root = new TrieNode();
    StringBuilder newSentence = new StringBuilder();

    public AutocompleteSystem(String[] sentences, int[] times) {
        for(int i = 0;i<sentences.length;i++){
            createTrie(sentences[i],times[i]);
        }

    }

    private void createTrie(String s, int times) {
        TrieNode curr = root;
        for(Character c : s.toCharArray()){
            if(!curr.children.containsKey(c)){
                TrieNode child = new TrieNode();
                child.ch = c;
                curr.children.put(c,child);
            }
            curr = curr.children.get(c);
        }
        curr.isWord = true;
        curr.times = times;
    }

    public List<String> input(char c) {
        if(c == '#'){
            createTrie(newSentence.toString(),1);
            return new ArrayList<>();
        }

        newSentence.append(c);
        List<String> res= getHottest(newSentence);
        return res;
    }

    private List<String>  getHottest(StringBuilder newSentence) {
        List<String> res = new ArrayList<>();

        TrieNode curr = root;
        for(Character c : newSentence.toString().toCharArray()){
            if(!curr.children.containsKey(c)){
                return new ArrayList<>();
            }
            curr = curr.children.get(c);
        }
        PriorityQueue<StatementTimes> validStatements = new PriorityQueue<>(new Comparator<StatementTimes>() {
            @Override
            public int compare(StatementTimes o1, StatementTimes o2) {
                return Integer.compare(o2.times, o1.times);
            }
        });
        PriorityQueue<StatementTimes> pq = helper(curr, validStatements, new StringBuilder());
            while (res.size()<=3 && !pq.isEmpty()){
                StatementTimes st = pq.poll();
                if(!pq.isEmpty() && st.times>pq.peek().times){
                    StatementTimes st2 = pq.poll();
                    int st1Ascii = 0;
                    int st2Ascii = 0;
                    for (Character c : st.statement.toCharArray()) {
                        st1Ascii += (int) c;
                    }
                    for (Character c : st2.statement.toCharArray()) {
                        st2Ascii += (int) c;
                    }
                    if (st1Ascii >= st2Ascii) {
                        pq.add(st);
                        res.add(st.statement);
                    } else {
                        pq.add(st2);
                        res.add(st2.statement);
                    }
                }else {
                   res.add(st.statement);
                }
            }
        return res;
    }

    private PriorityQueue<StatementTimes> helper(TrieNode curr, PriorityQueue<StatementTimes> validStatements, StringBuilder sb) {
        for(TrieNode child : curr.children.values()){
           if(child.isWord){
               sb.append(child.ch);
               StatementTimes statementTimes = new StatementTimes();
               statementTimes.times = curr.times;
               statementTimes.statement = newSentence.toString() + sb;
               validStatements.add(statementTimes);
               return validStatements;
           }
           sb.append(child.ch);
           helper(child,validStatements, sb);
           sb.deleteCharAt(sb.length()-1);
        }

        return validStatements;
    }

    public static void main(String[] args) {
        String[] sentence = {"i love you","island", "iroman", "i love leetcode"};
        int[] times = {5, 3, 2, 2};
        AutocompleteSystem as = new AutocompleteSystem(sentence,times);
       List<String> res =  as.input('i');
        as.input(' ');
        as.input('a');
        as.input('#');

    }
}
