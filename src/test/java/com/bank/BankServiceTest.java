package com.bank;

import com.bank.model.Account;
import com.bank.model.Customer;
import com.bank.model.Transaction;
import com.bank.model.TransactionType;
import com.bank.service.BankService;
import com.bank.service.SavingsBank;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BankServiceTest {
    @Test
    void shouldCreateTransaction() {
        BankService bank = new SavingsBank("FNB");

        Customer c = new Customer(1, "John");
        Account acc = new Account("A1", 100);
        c.addAccount(acc);

        bank.addCustomer(c);

        Transaction txn = bank.createTransaction(1, "A1", TransactionType.DEPOSIT, 50);

        assertEquals("PENDING", txn.status());
    }

    @Test
    void shouldProcessTransaction() {
        BankService bank = new SavingsBank("FNB");

        Customer c = new Customer(1, "John");
        Account acc = new Account("A1", 100);
        c.addAccount(acc);

        bank.addCustomer(c);

        bank.createTransaction(1, "A1", TransactionType.DEPOSIT, 50);

        Transaction processed = bank.processNextTransaction();

        assertEquals("COMPLETED", processed.status());
    }

    @Test
    void shouldReturnNullIfNoTransactions() {
        BankService bank = new SavingsBank("FNB");

        assertNull(bank.processNextTransaction());
    }

    @Test
    void shouldThrowIfAccountInactive() {
        BankService bank = new SavingsBank("FNB");

        Customer c = new Customer(1, "John");
        Account acc = new Account("A1", 100);
        acc.deactivate();
        c.addAccount(acc);

        bank.addCustomer(c);

        assertThrows(
                IllegalArgumentException.class,
                () -> bank.createTransaction(1, "A1", TransactionType.WITHDRAWAL, 20)
        );
    }
}
