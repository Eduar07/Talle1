package com.eduar;


public class SavingsAccount extends Account {
    public void addInterest(double rate) {
        balance += balance * rate;
    }
}