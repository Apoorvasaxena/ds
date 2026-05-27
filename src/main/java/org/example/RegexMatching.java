//package org.example;
//
//public class RegexMatching {
//    TrieNode root;
//    public boolean isMatch(String s, String regex) {
//    root = new TrieNode();
//    TrieNode cur = root;
//    for(char c:s.toCharArray()){
//        if(!cur.children.containsKey(c)){
//            TrieNode child = new TrieNode();
//            child.val = c;
//            root.children.put(c, child);
//        }
//        cur.isLeaf = true;
//        cur = cur.children.get(c);
//
//    }
//    return search(regex,s);
//    }
//    private boolean search(String regex, String s){
//        TrieNode curr = root;
//        char pc = regex.charAt(0);
//        for(int i = 0;i<regex.length();i++){
//            if(!curr.children.containsKey(regex.charAt(i))){
//                char cc = regex.charAt(i);
//                if(cc == '.'){
//                    pc = curr.val;
//                    continue;
//                }else if(cc == '*') {
//                    if(regex.charAt(i - 1) == curr.val) {
//                        curr = curr.children.get(curr.val);
//                    }
//                    }
//                  else if(regex.charAt(i-1) == '.'){
//                        while(curr!=null & regex.charAt(i-1)==pc){
//                            curr = curr.children.get(pc);
//                        }
//                    }
//                    else return false;
//                }
//            }
//            curr = curr.children.get(regex.charAt(i));
//        }
//
//        return curr.isLeaf;
//    }
//
//    public static void main(String[] args) {
//        RegexMatching regexMatching = new RegexMatching();
//        System.out.println(regexMatching.isMatch("aa","a*"));
//    }
//
//}
