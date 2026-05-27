package org.example;

public class KthCharacter {
    public char kthCharacter(int k) {
        return solve(k);

    }
    char solve(int k) {

        // if we need first char, its originally given 'a'
        if (k == 1) return 'a';

        // find the closest power of 2, greater than k
        int n = 1;
        while(n < k) {
            n*=2;
        }
        // in string of length:n, find kth index char
        // is equal to string of length:n/2, find kth - n/2 char

        char toFind = solve(k - (n/2));
        // but the char will have ASCII value 1 less, as it was changed
        // to next char
        return (char) (toFind + 1);
    }

    public static void main(String[] args) {
        KthCharacter k = new KthCharacter();
        System.out.println(k.kthCharacter(100));
    }
}
