package org.example;

public class KthGrammer {
    public int kthGrammar(int n, int k) {
        if(k == 1)  return 0;
        else if(k % 2==0)  return kthGrammar(n-1, (k+1)/2);        // If k is odd, return previous val
        else    return kthGrammar(n-1, k/2) == 0 ? 1 : 0;                   // If k is even, return previous val flipped

    }

    public static void main(String[] args) {
        KthGrammer k = new KthGrammer();
        System.out.println(k.kthGrammar(2,2));
    }
}
