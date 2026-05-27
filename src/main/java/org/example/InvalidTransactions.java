package org.example;

import java.util.*;

public class InvalidTransactions {
    class Transaction{
        String name;
        int min;
        int amt;
        String city;
        Transaction(String t){
            String[] s = t.split(",");
            this.name = s[0];
            this.min = Integer.parseInt(s[1]);
            this.amt = Integer.parseInt(s[2]);
            this.city = s[3];
        }
    }
    public List<String> invalidTransactions(String[] transactions) {
        List<Transaction> list = new ArrayList<>();
        List<String> res = new ArrayList<>();

        for(String s : transactions){
        list.add(new Transaction(s));
        }
        list.sort(Comparator.comparing((Transaction t) -> t.name)
                .thenComparing(t -> t.min));
       for(int i = 1;i<list.size();i++){
           Transaction t = list.get(i);
           if(t.amt>1000){
               res.add(t.name+ "," +t.min+","+t.amt+ ","+t.city);
               continue;
           }
           if(t.name.equals(list.get(i-1).name) && !t.city.equals(list.get(i-1).city) && t.min - list.get(i-1).min<=60){
               res.add(list.get(i-1).name+ "," +list.get(i-1).min+","+list.get(i-1).amt+ ","+list.get(i-1).city);
               res.add(t.name+ "," +t.min+","+t.amt+ ","+t.city);
               continue;
           }
       }
       return res;
    }
}
