package com.sqe.smartbank;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BankTest {
    private Bank bank;

    @BeforeEach
    void setUp() {
        bank = new Bank();
        bank.createAccount("A1", "Sheraz", 1000);
        bank.createAccount("A2", "Ali", 500);
    }

    @Test
    void testCreateAccount() {
        assertEquals(2, bank.getAccounts().size(), "Bank should have 2 accounts");
    }

    @Test
    void testDeposit() {
        bank.deposit("A1", 500);
        assertEquals(1500, bank.findAccount("A1").getBalance());
    }

    @Test
    void testWithdraw() {
        bank.withdraw("A2", 200);
        assertEquals(300, bank.findAccount("A2").getBalance());
    }

    @Test
    void testTransfer() {
        bank.transfer("A1", "A2", 300);
        assertEquals(700, bank.findAccount("A1").getBalance());
        assertEquals(800, bank.findAccount("A2").getBalance());
    }

    @Test
    void testInsufficientFundsTransfer() {
        double before = bank.findAccount("A2").getBalance();
        bank.transfer("A2", "A1", 1000); // should fail
        assertEquals(before, bank.findAccount("A2").getBalance());
    }
}
