package com.sqe.smartbank;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        Scanner input = new Scanner(System.in);

        System.out.println("=== Welcome to SmartBank ===");

        while (true) {
            System.out.println("\n1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. View Accounts");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int option;
            try {
                option = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number between 1 and 6.");
                continue;
            }

            switch (option) {
                case 1:
                    System.out.print("Enter account number: ");
                    String accNo = input.nextLine();
                    System.out.print("Enter account holder name: ");
                    String name = input.nextLine();
                    System.out.print("Enter initial balance: ");
                    double balance = Double.parseDouble(input.nextLine());
                    bank.createAccount(accNo, name, balance);
                    break;

                case 2:
                    System.out.print("Enter account number: ");
                    accNo = input.nextLine();
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = Double.parseDouble(input.nextLine());
                    bank.deposit(accNo, depositAmount);
                    break;

                case 3:
                    System.out.print("Enter account number: ");
                    accNo = input.nextLine();
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = Double.parseDouble(input.nextLine());
                    bank.withdraw(accNo, withdrawAmount);
                    break;

                case 4:
                    System.out.print("Enter sender account number: ");
                    String fromAcc = input.nextLine();
                    System.out.print("Enter receiver account number: ");
                    String toAcc = input.nextLine();
                    System.out.print("Enter amount to transfer: ");
                    double transferAmount = Double.parseDouble(input.nextLine());
                    bank.transfer(fromAcc, toAcc, transferAmount);
                    break;

                case 5:
                    bank.viewAccounts();
                    break;

                case 6:
                    System.out.println("Thank you for using SmartBank!");
                    input.close();
                    return;

                default:
                    System.out.println("Invalid option. Please choose between 1–6.");
            }
        }
    }
}
