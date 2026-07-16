package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Account {

    private final String accountNumber;
    private final String holderName;
    private double balance;
    // Transaction history per account
    private final List<String> transactions;

    public Account(String accountNumber, String holderName, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = initialDeposit;
        this.transactions = new ArrayList<>();
        logTransaction("Account opened with deposit: $" + String.format("%.2f", initialDeposit));
    }

    public boolean deposit(double amount) {
        if (amount <= 0) return false;
        balance += amount;
        logTransaction("Deposited: $" + String.format("%.2f", amount) + " | Balance: $" + String.format("%.2f", balance));
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) return false;
        balance -= amount;
        logTransaction("Withdrew:  $" + String.format("%.2f", amount) + " | Balance: $" + String.format("%.2f", balance));
        return true;
    }

    private void logTransaction(String detail) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        transactions.add("[" + timestamp + "] " + detail);
    }

    public String getAccountNumber() { return accountNumber; }
    public String getHolderName()    { return holderName; }
    public double getBalance()       { return balance; }

    public List<String> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    @Override
    public String toString() {
        return String.format("| %-15s | %-20s | $%-12.2f |", accountNumber, holderName, balance);
    }
}
