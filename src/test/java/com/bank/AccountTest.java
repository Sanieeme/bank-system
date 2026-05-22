package com.bank;

import com.bank.model.Account;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class AccountTest {
    @Test
    void shouldDepositMoney() {
        Account acc = new Account("ACC1", 100);

        acc.deposit(50);

        assertEquals(150, acc.balance());
    }

    @Test
    void shouldWithdrawMoney() {
        Account acc = new Account("ACC1", 100);

        acc.withdraw(40);

        assertEquals(60, acc.balance());
    }

    @Test
    void shouldFailWithdrawIfInsufficientFunds() {
        Account acc = new Account("ACC1", 50);

        assertThrows(IllegalArgumentException.class, () -> acc.withdraw(100));
    }
}
