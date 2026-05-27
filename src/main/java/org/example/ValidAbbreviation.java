package org.example;

public class ValidAbbreviation {

    public boolean validWordAbbreviation(String word, String abbr) {
        int num = 0;
        int i = 0;
        while(i<abbr.length()){
            if(Character.isDigit(abbr.charAt(i))){
                if((int) abbr.charAt(i) == 0){
                    return false;
                }
                String digit = String.valueOf(abbr.charAt(i));
                if(i+1<abbr.length() && Character.isDigit(abbr.charAt(i+1))){
                    digit = digit+ String.valueOf(abbr.charAt(i+1));
                    if(i+2<abbr.length() && Character.isDigit(abbr.charAt(i+2))){
                        return false;
                    }
                    i++;
                }

                num = num + Integer.valueOf(digit);
            }else{
                if(word.charAt(num) != abbr.charAt(i)){
                    return false;
                }
                num++;
            }
            i++;
        }
        return num == word.length();

    }

    public static void main(String[] args) {
        ValidAbbreviation validAbbreviation = new ValidAbbreviation();
        validAbbreviation.validWordAbbreviation("abbde","a1b01e");
    }
}
