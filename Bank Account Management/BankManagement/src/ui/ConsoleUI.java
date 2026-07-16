package ui;

import model.Account;
import service.BankService;

import java.util.Collection;
import java.util.Scanner;

public class ConsoleUI {

    private final BankService bank = new BankService();
    private final Scanner scanner = new Scanner(System.in);

    public void start() {
        printBanner();
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> createAccount();
                case "2" -> deposit();
                case "3" -> withdraw();
                case "4" -> viewBalance();
                case "5" -> viewAllAccounts();
                case "6" -> viewTransactionHistory();
                case "0" -> { running = false; print("\n  Goodbye! Have a great day.\n"); }
                default  -> print("  Invalid option. Please try again.");
            }
        }
        scanner.close();
    }

    private void createAccount() {
        print("\n--- Create Account ---");
        String name = prompt("  Enter account holder name : ");
        double deposit = readAmount("  Enter initial deposit     : $");
        try {
            Account acc = bank.createAccount(name, deposit);
            print("  Account created successfully!");
            print("  Your account number is : " + acc.getAccountNumber());
        } catch (IllegalArgumentException e) {
            print("  Error: " + e.getMessage());
        }
    }

    private void deposit() {
        print("\n--- Deposit ---");
        String accNum = prompt("  Enter account number : ");
        if (!validate(accNum)) return;
        double amount = readAmount("  Enter deposit amount : $");
        if (bank.deposit(accNum, amount)) {
            print("  Deposit successful. New balance: $" + String.format("%.2f", bank.find(accNum).getBalance()));
        } else {
            print("  Deposit failed. Amount must be greater than zero.");
        }
    }

    private void withdraw() {
        print("\n--- Withdraw ---");
        String accNum = prompt("  Enter account number : ");
        if (!validate(accNum)) return;
        double amount = readAmount("  Enter withdrawal amount : $");
        if (bank.withdraw(accNum, amount)) {
            print("  Withdrawal successful. New balance: $" + String.format("%.2f", bank.find(accNum).getBalance()));
        } else {
            print("  Withdrawal failed. Check amount or insufficient funds.");
        }
    }

    private void viewBalance() {
        print("\n--- View Balance ---");
        String accNum = prompt("  Enter account number : ");
        if (!validate(accNum)) return;
        Account acc = bank.find(accNum);
        print("  Holder  : " + acc.getHolderName());
        print("  Balance : $" + String.format("%.2f", acc.getBalance()));
    }

    private void viewAllAccounts() {
        print("\n--- All Accounts ---");
        Collection<Account> all = bank.getAllAccounts();
        if (all.isEmpty()) {
            print("  No accounts found.");
            return;
        }
        print("+------------------+----------------------+----------------+");
        print("| Account Number   | Holder Name          | Balance        |");
        print("+------------------+----------------------+----------------+");
        for (Account acc : all) {
            print(acc.toString());
        }
        print("+------------------+----------------------+----------------+");
    }

    private void viewTransactionHistory() {
        print("\n--- Transaction History ---");
        String accNum = prompt("  Enter account number : ");
        if (!validate(accNum)) return;
        Account acc = bank.find(accNum);
        print("  Transactions for " + acc.getHolderName() + " (" + accNum + "):");
        for (String tx : acc.getTransactions()) {
            print("  " + tx);
        }
    }

    private boolean validate(String accNum) {
        if (!bank.accountExists(accNum)) {
            print("  Account not found: " + accNum);
            return false;
        }
        return true;
    }

    private double readAmount(String promptText) {
        while (true) {
            try {
                String input = prompt(promptText);
                double val = Double.parseDouble(input);
                if (val < 0) { print("  Amount cannot be negative."); continue; }
                return val;
            } catch (NumberFormatException e) {
                print("  Please enter a valid number.");
            }
        }
    }

    private String prompt(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    private void print(String message) {
        System.out.println(message);
    }

    private void printBanner() {
        print("╔═════════════════════════════════╗");
        print("║      BANK MANAGEMENT SYSTEM     ║");
        print("╚═════════════════════════════════╝");
    }

    private void printMenu() {
        print("\n  [1] Create Account");
        print("  [2] Deposit");
        print("  [3] Withdraw");
        print("  [4] View Balance");
        print("  [5] View All Accounts");
        print("  [6] Transaction History");
        print("  [0] Exit");
        System.out.print("\n  Choose an option: ");
    }
}
