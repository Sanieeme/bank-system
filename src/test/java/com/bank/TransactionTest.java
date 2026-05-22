package com.bank;

import com.bank.model.Account;
import com.bank.model.Transaction;
import com.bank.model.TransactionType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TransactionTest {
    @Test
    void shouldCreatePendingTransaction() {
        Account acc = new Account("A1", 100);

        Transaction txn = new Transaction(1, acc, TransactionType.DEPOSIT, 50);

        assertEquals("PENDING", txn.status());
    }
}
