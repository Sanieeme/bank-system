package com.bank.model;

public class Account {
    private String accountNumber;
    private double balance;
    private boolean active;

    public Account(String accountNumber, double initialBalancee) {
        this.accountNumber = accountNumber;
        this.balance = initialBalancee;
        this.active = true;
    }
    public String accountNumber() {
        return accountNumber;
    }

    public double balance(){
        return balance;
    }
    public boolean isActive() {
        return active;
    }
    public void deposit(double balance){
        this.balance += balance;
    }
    public void withdraw(double amount){
        if (amount > balance){
            throw new IllegalArgumentException("amount greater than balance");
        }
        this.balance -= amount;
    }
    public void deactivate(){
        this.active = false;
    }
    public String toString(){
        return accountNumber();
    }
}
