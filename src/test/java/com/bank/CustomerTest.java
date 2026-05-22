package com.bank;

import com.bank.model.Account;
import com.bank.model.Customer;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CustomerTest {
    @Test
    void shouldAddAccount() {
        Customer c = new Customer(1, "John");

        c.addAccount(new Account("A1", 100));

        assertEquals(1, c.accounts().size());
    }

    @Test
    void shouldReturnDefensiveCopy() {
        Customer c = new Customer(1, "John");

        List<Account> accounts = c.accounts();
        accounts.clear();

        assertEquals(0, c.accounts().size());
    }
}
