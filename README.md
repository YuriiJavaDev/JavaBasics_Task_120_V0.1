# Secure Bank Account Demo (JavaBasics_Task_120_V0.1)

## 📖 Description
This project demonstrates strict **encapsulation** — one of the core principles of object-oriented programming.

The account balance is completely hidden from external code (private field).  
Any modification of the balance is possible **only** through a controlled public method.

## 📋 Requirements Compliance

**Task:** Create a highly secure bank account with no direct access to balance.

**Key requirements:**
- Account class: `CustomerBankAccount`
- Balance field: `private int accountBalance`
- Only allowed way to add money: `deposit(int amount)` method
- Direct attempt to modify `accountBalance` from outside → **compilation error**
- Application entry point (`main`) only calls `DataInitializer.openAccountSession()`
- Output chain: `init` → `logic` → `format` → `print`

## 🚀 Architectural Stack
- **Clean Chain Pattern**: `Init` → `Logic` → `Format` → `Print`
- **Strict encapsulation** of balance (private field, no public setter)
- **Zero direct field access** from `runner`, `init`, `logic`, `format`, `print` packages
- Minimal `main` method — single line of code

## 🏗️ Implementation Details
- Balance is initialized to 0
- Required initial deposit of 1000 is performed **only** via business logic method
- Any attempt to write `account.accountBalance = 999999;` causes a compilation error
- Output is prepared by a dedicated formatting class

## 📋 Expected result

```text
Current balance: 1000
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    ├── runner/
                    │   └── BankApp.java
                    ├── init/
                    │   └── DataInitializer.java
                    ├── logic/
                    │   └── BankService.java
                    ├── model/
                    │   └── CustomerBankAccount.java
                    ├── format/
                    │   └── ResultFormatter.java
                    └── print/
                        └── ConsolePrinter.java

Code
```java
package com.yurii.pavlenko.logic;

import com.yurii.pavlenko.model.CustomerBankAccount;

public class BankService {

    private static final int INITIAL_DEPOSIT = 1000;

    public void depositInitialAmount(CustomerBankAccount account) {
        account.deposit(INITIAL_DEPOSIT);
    }
}
```
```java
package com.yurii.pavlenko.init;

import com.yurii.pavlenko.format.ResultFormatter;
import com.yurii.pavlenko.logic.BankService;
import com.yurii.pavlenko.model.CustomerBankAccount;
import com.yurii.pavlenko.print.ConsolePrinter;

public class DataInitializer {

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
```

## 📋 Critical encapsulation check (must NOT compile):
```java
// account.accountBalance = 999999;   // Compilation error: The field is not visible
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
