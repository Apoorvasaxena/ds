package org.example;

public class MinRemoveToMakeStringValid
{
    public String minRemoveToMakeValid(String s) {

        StringBuilder sb = new StringBuilder();
        int start = 0;
        int openCnt = 0;
        int closeCnt = 0;
        while(start<s.length()){
            if(Character.isAlphabetic(s.charAt(start))){
                sb.append(s.charAt(start));
                start++;
            }
            else if(s.charAt(start)=='('){
                openCnt++;
                sb.append(s.charAt(start));
                start++;
            }
            else
            {
                if(openCnt>closeCnt){

                    openCnt--;
                    sb.append(s.charAt(start));
                    start++;
                }else {
                    start++;
                }
            }
        }
        return sb.toString();
    }
}
