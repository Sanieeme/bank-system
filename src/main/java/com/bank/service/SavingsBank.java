package com.bank.service;

import com.bank.model.Transaction;

public class SavingsBank extends BankService {

    // constructor
    public SavingsBank(String bankName) {
        super(bankName);
    }

    // override abstract method
    @Override
    protected void executeTransaction(Transaction txn) {

        System.out.println(
                "[SavingsBank] processing "
                        + txn.type()
                        + " for account "
                        + txn.account().accountNumber()
        );
    }
}
