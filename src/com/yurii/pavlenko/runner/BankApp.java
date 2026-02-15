package com.yurii.pavlenko.runner;

import com.yurii.pavlenko.init.DataInitializer;

/**
 * BankApp: Main entry point for the Secure Bank System.
 */
public class BankApp {

    public static void main(String[] args) {
        // Start the banking session
        DataInitializer.openAccountSession();
    }
}