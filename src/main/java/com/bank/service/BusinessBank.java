package com.bank.service;

import com.bank.model.Transaction;

public class BusinessBank extends BankService {

    // constructor
    public BusinessBank(String bankName) {
        super(bankName);
    }

    // override abstract method
    @Override
    protected void executeTransaction(Transaction txn) {

        System.out.println(
                "[BusinessBank] high-value transaction: "
                        + txn.amount()
        );
    }
}
