package com.sqe.smartbank;

public class Account {
    private String number;
    private String holder;
    private double balance;

    public Account(String number, String holder, double balance) {
        this.number = number;
        this.holder = holder;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount + " | New Balance: " + balance);
        } else {
            System.out.println("Deposit amount must be positive!");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + " | New Balance: " + balance);
        } else {
            System.out.println("Invalid withdraw amount or insufficient balance!");
        }
    }

    public String getNumber() { return number; }
    public String getHolder() { return holder; }
    public double getBalance() { return balance; }

    @Override
    public String toString() {
        return "Account{" +
                "number='" + number + '\'' +
                ", holder='" + holder + '\'' +
                ", balance=" + balance +
                '}';
    }
}
