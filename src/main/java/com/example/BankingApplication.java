
package com.example; 
import java.util.Scanner;

public class BankingApplication {

    static class Account {
        String name;
        String accountNumber;
        double balance;
        double minBalance;

        Account(String name, String accountNumber, double balance, double minBalance) {
            this.name = name;
            this.accountNumber = accountNumber;
            this.balance = balance;
            this.minBalance = minBalance;
        }

        void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
                System.out.println("Deposit successful.");
            } else {
                System.out.println("Invalid deposit amount.");
            }
        }

        void withdraw(double amount) {
            if (amount <= 0) {
                System.out.println("Invalid withdrawal amount.");
            } else if (balance - amount < minBalance) {
                System.out.println("Cannot withdraw. Minimum balance required: ₹" + minBalance);
            } else {
                balance -= amount;
                System.out.println("Withdrawal successful.");
            }
        }

        void checkBalance() {
            System.out.println("Current Balance: ₹" + balance);
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Banking System");

        System.out.print("Enter Account Holder Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Account Number: ");
        String accNumber = scanner.nextLine();

        System.out.println("Choose Account Type:");
        System.out.println("1. Savings (Min ₹2000)");
        System.out.println("2. Current (Min ₹5000)");
        System.out.print("Enter choice: ");

        int choice = scanner.nextInt();

        Account account;

        if (choice == 1) {
            account = new Account(name, accNumber, 2000, 2000);
        } else if (choice == 2) {
            account = new Account(name, accNumber, 5000, 5000);
        } else {
            System.out.println("Invalid choice. Program ending.");
            scanner.close();
            return;
        }

        account.checkBalance();

        while (true) {
            System.out.println("\nMenu");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int option = scanner.nextInt();

            switch (option) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    double depositAmount = scanner.nextDouble();
                    account.deposit(depositAmount);
                    break;

                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = scanner.nextDouble();
                    account.withdraw(withdrawAmount);
                    break;

                case 3:
                    account.checkBalance();
                    break;

                case 4:
                    System.out.println("Thank you for using Banking System!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}