package com.yurii.pavlenko.logic;

import com.yurii.pavlenko.model.CustomerBankAccount;

/**
 * Business logic related to account operations.
 */
public class BankService {

    private static final int INITIAL_DEPOSIT = 1000;

    /**
     * Performs the initial deposit required by the task.
     */
    public void depositInitialAmount(CustomerBankAccount account) {
        account.deposit(INITIAL_DEPOSIT);
    }
}