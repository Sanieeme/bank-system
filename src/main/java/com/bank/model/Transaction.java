package com.bank.model;

public class Transaction {
    private int transactionId;
    private Account account;
    private TransactionType type;
    private double amount;
    private String status;

    public Transaction(int id, Account account, TransactionType type, double amount) {
        this.transactionId = id;
        this.account = account;
        this.type = type;
        this.amount = amount;
        this.status = "PENDING";
    }
    public int transactionId() {
        return transactionId;
    }
    public Account account() {
        return account;
    }
    public TransactionType type() {
        return type;
    }
    public double amount() {
        return amount;
    }
    public String status() {
        return status;
    }
    public void updateStatus(String status) {
        this.status = status;
    }
    public String toString() {
        return transactionId + " " + account + " " + type + " " + amount + " " + status;
    }
}
