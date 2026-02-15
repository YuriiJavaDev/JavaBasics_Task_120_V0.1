package com.yurii.pavlenko.init;

import com.yurii.pavlenko.format.ResultFormatter;
import com.yurii.pavlenko.logic.BankService;
import com.yurii.pavlenko.model.CustomerBankAccount;
import com.yurii.pavlenko.print.ConsolePrinter;

/**
 * Responsible for application startup sequence and initial data setup.
 */
public class DataInitializer {

    /**
     * Opens a new account session with the required initial deposit (task requirement).
     * This method wires together the minimal components needed for the demo.
     */
    public static void openAccountSession() {
        CustomerBankAccount account = new CustomerBankAccount();

        BankService service = new BankService();
        service.depositInitialAmount(account);

        ResultFormatter formatter = new ResultFormatter();
        String message = formatter.formatBalance(account.getBalance());

        ConsolePrinter printer = new ConsolePrinter();
        printer.print(message);

        // For educational purpose — this line must cause compilation error
        // account.accountBalance = 9999;  // Error: accountBalance is not visible
    }
}