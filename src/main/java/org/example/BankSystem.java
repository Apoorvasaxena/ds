package org.example;

public class BankSystem {
    long[] balance;
    int N;
    public BankSystem(long[] balance) {
        this.balance = new long[balance.length+1];
        N = balance.length;
        this.balance[0] = 0;
        for(int i = 1;i<=balance.length;i++){
            this.balance[i] = balance[i-1];
        }

    }

    public boolean transfer(int account1, int account2, long money) {
        if(account1>N || account2>N || balance[account1]<money){
            return false;
        }
        balance[account1]-= money;
        balance[account2]+= money;
        return true;
    }

    public boolean deposit(int account, long money) {
        if(account>N){
            return false;
        }
        balance[account]+= money;
        return true;
    }

    public boolean withdraw(int account, long money) {
        if(account>N|| balance[account]<money){
            return false;
        }
        balance[account]-= money;
        return true;
    }

    public static void main(String[] args) {
        long[] in = {10,100,20,50,30};
        BankSystem bankSystem = new BankSystem(in);
        bankSystem.withdraw(3,10);
        bankSystem.transfer(5,1,20);
        bankSystem.deposit(5,20);
        bankSystem.transfer(3,4,15);
        bankSystem.withdraw(10,50);
    }
}
