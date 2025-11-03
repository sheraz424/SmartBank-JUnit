package com.sqe.smartbank;

import java.util.ArrayList;
import java.util.List;

public class Bank {
    private List<Account> accounts = new ArrayList<>();

    public void createAccount(String number, String holder, double balance) {
        Account account = new Account(number, holder, balance);
        accounts.add(account);
        System.out.println("✅ Account created successfully for " + holder);
    }

    public void deposit(String number, double amount) {
        Account acc = findAccount(number);
        if (acc != null) {
            acc.deposit(amount);
        } else {
            System.out.println("❌ Account not found!");
        }
    }

    public void withdraw(String number, double amount) {
        Account acc = findAccount(number);
        if (acc != null) {
            acc.withdraw(amount);
        } else {
            System.out.println("❌ Account not found!");
        }
    }

    public void transfer(String from, String to, double amount) {
        Account sender = findAccount(from);
        Account receiver = findAccount(to);
        if (sender == null || receiver == null) {
            System.out.println("❌ Invalid account number(s)!");
            return;
        }
        if (sender.getBalance() < amount) {
            System.out.println("⚠️ Insufficient funds for transfer!");
            return;
        }
        sender.withdraw(amount);
        receiver.deposit(amount);
        System.out.println("✅ Transfer successful!");
    }

    public void viewAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
        } else {
            System.out.println("\n=== All Accounts ===");
            for (Account a : accounts) {
                System.out.println(a);
            }
        }
    }


    public java.util.List<Account> getAccounts() {
        return accounts;
    }

    public Account findAccount(String number) {
        for (Account a : accounts) {
            if (a.getNumber().equals(number)) {
                return a;
            }
        }
        return null;
    }
}
