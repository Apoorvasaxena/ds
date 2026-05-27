package org.example;

import java.util.HashMap;
import java.util.Map;
/** time complexity -> Each tag insertion takes O(L) time.
 Total time for building the Trie = O(t * L).
 Outer loop: Iterates over the entire string (s) of length n → O(n)

 Inner loop: Traverses the Trie for matching words.

 In the worst case, this could traverse O(L) characters per index.
 Since the program only moves forward when a match is found, this results in a linear scan of s with occasional Trie lookups.
 Overall Complexity for Searching = O(n + L) ≈ O(n) in practical cases.

 Final Time Complexity : O(tL)+O(n)
 Worst Case: If tL ≈ n, it becomes O(n + tL).
 Average Case: O(n) (Trie lookup is fast and often terminates early).

 space complexity ->

 1. Trie Storage
 Each word is stored character by character.
 Each character node has at most 26 (or more for special characters) children.
 Total Trie space = O(tL).
 2. StringBuilder
 Stores a modified version of s → O(n).
 3. Other Variables
 A few pointers (word, tag, next, node) → O(1).
 Final Space Complexity : O(tL)+O(n)
 * */
public class TagWords {
    public static void main(String[] args) {
        TagWords tagWords = new TagWords();
        String s = "I visited San Francisco for work and stayed at Airbnb. I really loved the city and the home where I stayed.";
        String[][] tags = {{"airbnb", "business"}, {"san francisco", "city"}};
        String s1 = "I travelled to San Francisco for work and stayed at Airbnb. I really loved the city and the home where I stayed.I stayed with San and Francisco. They both were really good and san's hospitality was outstanding.";
        String[][] tags1 = {{"san", "person"},
                {"francisco", "person"},
                {"san francisco", "city"},
                {"Airbnb", "business"},
                {"city", "location"}};
//        System.out.println(tagWords.prepareTags(s,tags));
        System.out.println(tagWords.prepareTags(s1,tags1));
    }

    public String prepareTags(String str, String[][] tags) {
        Trie root = new Trie();
        //Build a Trie
        for (String[] tag : tags) {
            addToTrie(root, tag[0].toLowerCase(), tag[1]);
            System.out.println(root);
        }
        StringBuilder sb = new StringBuilder();
        String word = null;
        String tag = null;
        int next = -1;
        for (int i = 0; i < str.length(); ) {
            int j = i;
            Trie node = root;
            //Search for a word in the trie character by character.
            while (j < str.length() && node.c.get(Character.toLowerCase(str.charAt(j))) != null) {
                node = node.c.get(Character.toLowerCase(str.charAt(j)));
                j++;
                if (node.word != null) {
                    word = node.word;
                    tag = node.tag;
                    next = j;
                }
            }
            //Word found
            if (word != null) {
                /** str.substring(i, next) : ensures we get the same case(lower or upper) in output, appending word instead
                 *
                 */
                sb.append("[" + tag + "]{" + str.substring(i, next) + "}");
                word = null;
                tag = null;
                i = next;
            } else {
                sb.append(str.charAt(i++));
            }
            //System.out.println(sb.toString());
        }
        return sb.toString();
    }

    private void addToTrie(Trie root, String word, String tag) {
        Trie node = root;
        for (char ch : word.toCharArray()) {
            if (node.c.get(ch) == null) {
                node.c.put(ch, new Trie());
            }
            node = node.c.get(ch);
        }
        node.word = word;
        node.tag = tag;
    }

    private static class Trie {
        Map<Character, Trie> c = new HashMap<>();
        String word = null;
        String tag = null;

        @Override
        public String toString() {
            return "{" + c + ", word:" + word + ", tag:" + tag + "}";
        }
    }
}

