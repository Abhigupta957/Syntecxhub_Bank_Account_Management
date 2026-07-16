package service;

import model.Account;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class BankService {

    // HashMap gives O(1) lookup by account number
    private final Map<String, Account> accounts = new HashMap<>();
    private final AtomicInteger idSequence = new AtomicInteger(1000);

    public Account createAccount(String holderName, double initialDeposit) {
        if (holderName == null || holderName.isBlank()) {
            throw new IllegalArgumentException("Holder name cannot be empty.");
        }
        if (initialDeposit < 0) {
            throw new IllegalArgumentException("Initial deposit cannot be negative.");
        }
        String accountNumber = "ACC" + idSequence.incrementAndGet();
        Account account = new Account(accountNumber, holderName.trim(), initialDeposit);
        accounts.put(accountNumber, account);
        return account;
    }

    public boolean deposit(String accountNumber, double amount) {
        Account account = find(accountNumber);
        if (account == null) return false;
        return account.deposit(amount);
    }

    public boolean withdraw(String accountNumber, double amount) {
        Account account = find(accountNumber);
        if (account == null) return false;
        return account.withdraw(amount);
    }

    public Account find(String accountNumber) {
        return accounts.get(accountNumber);
    }

    public Collection<Account> getAllAccounts() {
        return accounts.values();
    }

    public boolean accountExists(String accountNumber) {
        return accounts.containsKey(accountNumber);
    }
}
