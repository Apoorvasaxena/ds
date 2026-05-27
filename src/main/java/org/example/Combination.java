package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Combination {

    public boolean isMatch(String s, String x) {
        Stack<Character> stack = new Stack<>();
        int i = 0;
        int j = 0;
        while(i<s.length() && j<x.length()){
            if(s.charAt(i) == x.charAt(j)){
                i++;
                j++;
            }else{
                if(x.charAt(j) =='.'){
                    stack.push('.');
                    i++;
                    j++;
                }else if(x.charAt(j) == '*'){
                    char c;
                    if(j>0 && !stack.isEmpty() && (s.charAt(i) == stack.peek() || stack.peek() == '.')){
                        if(stack.peek() == '.'){
                          c =  s.charAt(i);
                            stack.pop();
                        }else{
                            c = stack.pop();
                        }
                        while(j < x.length() && x.charAt(j) =='*'){
                            j++;
                        }
                    }else if(s.charAt(i) == x.charAt(j-1)){
                        c = s.charAt(i);
                        while(j < x.length() && x.charAt(j) =='*'){
                            j++;
                        }
                    }
                    else{
                        if(!stack.isEmpty()){
                            stack.pop();
                        }
                       j++;
                    }
                }else {
                    stack.push(x.charAt(j));
                    j++;
                }
            }
        }
        while(!stack.isEmpty()){
            if(stack.pop()!='.'){
                return false;
            }
        }
        return i == s.length() && j == x.length();
    }

    public static void main(String[] args) {
        Combination combination = new Combination();
        System.out.println(combination.isMatch("aaa","a*a"));
    }
}
