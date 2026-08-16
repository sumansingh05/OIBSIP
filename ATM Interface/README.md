# ATM Interface

A console-based Automated Teller Machine (ATM) simulation written in Java.

## Description
This program simulates a simple banking ATM. A user logs in with a User ID and
PIN, then can view transaction history, withdraw, deposit, and transfer funds
between accounts. All data is held in memory for the session.

## Features
- **Secure login** — User ID + PIN authentication with a maximum of 3 attempts.
- **Transaction History** — Lists all transactions made during the current session.
- **Withdraw** — Deducts funds with an insufficient-balance check.
- **Deposit** — Adds funds to the account.
- **Transfer** — Moves funds to another account by account ID (self-transfer blocked).
- **Session balance display** — Current balance shown in the main menu.

## Technologies
- Java 17
- Standard library only (`java.util`, `java.text`)

## Demo accounts
| User ID | PIN  | Account ID | Starting Balance |
|---------|------|------------|------------------|
| user1   | 1111 | ACC1001    | $5000.00         |
| user2   | 2222 | ACC1002    | $2500.00         |
| user3   | 3333 | ACC1003    | $1000.00         |

## How to run
```bash
javac *.java
java Main
```

## Project structure
| File          | Responsibility                                               |
|---------------|--------------------------------------------------------------|
| `Main.java`   | Entry point; creates the bank and starts the ATM.            |
| `Bank.java`   | Stores accounts and handles authentication / lookup.         |
| `ATM.java`    | Drives the login flow and the main menu.                     |
| `Account.java`| Represents a bank account and its balance / transactions.    |
| `Transaction.java` | Represents a single deposit / withdrawal / transfer.   |
