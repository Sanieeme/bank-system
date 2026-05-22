package com.bank.service;

import com.bank.model.Account;
import com.bank.model.Customer;
import com.bank.model.Transaction;
import com.bank.model.TransactionType;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class BankService {
    private String bankName;
    private Map<Integer, Customer> customers;
    private List<Transaction> transactions;
    private int transactionCounter;

    public BankService(String bankName) {
        this.bankName = bankName;
        this.customers = new HashMap<>();
        this.transactions = new ArrayList<>();
        this.transactionCounter = 0;
    }
    public void addCustomer(Customer customer) {
        customers.put(customer.customerId(), customer);
    }
    public Customer getCustomer(int customerId) {
        return customers.getOrDefault(customerId, null);
    }
    public Map<Integer, Customer>  getAllCustomers() {
        return new HashMap<>(customers);
    }
    public Transaction createTransaction(int customerId, String accountNumber, TransactionType type, double amount){
        if (!customers.containsKey(customerId)) {
            throw new IllegalArgumentException("Customer id " + customerId + " does not exist");
        }
        if (accountNumber == null || accountNumber.isEmpty()) {
            throw new IllegalArgumentException("Account number is null or empty");
        }
        Account account = new Account(accountNumber, amount);
        Transaction transaction = new Transaction(++transactionCounter, account, type, amount);
        transactions.add(transaction);
        return transaction;
    }
    public Transaction processNextTransaction(){
        for (Transaction txn : transactions) {

            if (txn.status().equals("PENDING")) {

                txn.updateStatus("PROCESSING");

                executeTransaction(txn);

                if (txn.type() == TransactionType.DEPOSIT) {

                    txn.account().deposit(txn.amount());

                } else if (txn.type() == TransactionType.WITHDRAWAL) {

                    txn.account().withdraw(txn.amount());
                }

                txn.updateStatus("COMPLETED");

                // return full transaction
                return txn;
            }
        }

        return null;

    }
    protected abstract void executeTransaction(Transaction txn);
}
