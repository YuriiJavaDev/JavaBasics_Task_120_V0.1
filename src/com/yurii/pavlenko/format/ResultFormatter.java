package com.yurii.pavlenko.format;

/**
 * Prepares output strings in a consistent format.
 */
public class ResultFormatter {

    private static final String BALANCE_MESSAGE = "Current balance: %d";

    public String formatBalance(int balance) {
        return String.format(BALANCE_MESSAGE, balance);
    }
}