package com.bank.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Customer {
    private int customerId;
    private String name;
    private List<Account> accounts;

    public Customer(int customerId, String name) {
        this.customerId = customerId;
        this.name = name;
        this.accounts = new ArrayList<>();
    }

    public int customerId() {
        return customerId;
    }

    public String name() {
        return name;
    }

    public List<Account> account() {
        return new ArrayList<>(accounts);
    }

    public void addAccount(Account a1) {
        accounts.add(a1);
    }

    public void removeAccount(Account a1) {
        accounts.remove(a1);
    }

    public String toString() {
        return customerId + " " + name;
    }
}
