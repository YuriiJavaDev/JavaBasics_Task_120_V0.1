package com.yurii.pavlenko.model;

/**
 * Represents a customer's bank account.
 * Balance is fully encapsulated — no direct access from outside.
 */
public class CustomerBankAccount {

    private int accountBalance;

    public CustomerBankAccount() {
        this.accountBalance = 0;
    }

    public void deposit(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        accountBalance += amount;
    }

    public int getBalance() {
        return accountBalance;
    }
}