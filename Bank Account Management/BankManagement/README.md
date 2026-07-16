# Bank Management System

A simple yet functional console-based bank account management system built in Java. This application allows users to create accounts, perform deposits and withdrawals, check balances, and view complete transaction histories.

## Features

- **Create Account** - Open a new bank account with an initial deposit
- **Deposit Money** - Add funds to an existing account
- **Withdraw Money** - Safely withdraw funds with balance validation
- **View Balance** - Check the current balance of any account
- **View All Accounts** - Display a summary of all registered accounts
- **Transaction History** - View complete timestamped transaction records for any account

## Project Structure

```
BankManagement/
├── src/
│   ├── Main.java                 # Entry point
│   ├── model/
│   │   └── Account.java          # Account entity with transaction logging
│   ├── service/
│   │   └── BankService.java      # Core banking logic and account management
│   └── ui/
│       └── ConsoleUI.java        # Console-based user interface
└── README.md
```

## Architecture

### Components

- **Account Model** - Represents a bank account with account number, holder name, balance, and transaction history
- **BankService** - Business logic layer managing account creation, deposits, withdrawals, and account lookups using a HashMap for O(1) performance
- **ConsoleUI** - Presentation layer providing an interactive menu-driven interface

## Requirements

- Java 8 or higher
- No external dependencies

## Compilation

Navigate to the source directory and compile all Java files:

```bash
cd BankManagement/src
javac *.java model/*.java service/*.java ui/*.java
```

Or compile to a specific output directory:

```bash
javac -d ../out -sourcepath src Main.java model/Account.java service/BankService.java ui/ConsoleUI.java
```

## Running the Application

From the `src` directory:

```bash
java Main
```

Or if compiled to an output directory:

```bash
java -cp ../out Main
```

## Usage

1. **Create Account**
   - Select option 1
   - Enter account holder name
   - Enter initial deposit amount

2. **Deposit Money**
   - Select option 2
   - Enter your account number
   - Enter deposit amount

3. **Withdraw Money**
   - Select option 3
   - Enter your account number
   - Enter withdrawal amount (must not exceed balance)

4. **Check Balance**
   - Select option 4
   - Enter your account number

5. **View All Accounts**
   - Select option 5
   - Displays a formatted table of all accounts and balances

6. **Transaction History**
   - Select option 6
   - Enter your account number
   - View all timestamped transactions for that account

7. **Exit**
   - Select option 0 to quit the application

## Account Numbering

Each account is automatically assigned a unique account number starting with `ACC1001`, `ACC1002`, etc.

## Key Features

- **Timestamp Logging** - Every transaction is recorded with date and time (yyyy-MM-dd HH:mm:ss format)
- **Input Validation** - Prevents negative amounts and invalid account access
- **Formatted Output** - Clean console display with banners and formatted tables
- **Transaction Immutability** - Transaction history is read-only to prevent tampering

## Example Session

```
╔═════════════════════════════════╗
║      BANK MANAGEMENT SYSTEM     ║
╚═════════════════════════════════╝

  [1] Create Account
  [2] Deposit
  [3] Withdraw
  [4] View Balance
  [5] View All Accounts
  [6] Transaction History
  [0] Exit

  Choose an option: 1

--- Create Account ---
  Enter account holder name : John Doe
  Enter initial deposit     : $1000
  Account created successfully!
  Your account number is : ACC1001
```

## Future Enhancements

- Account deletion and closure
- Interest calculation
- Loan management
- Multi-user authentication
- File-based persistence
- Database integration
- Concurrent transaction handling

## License

This project is open source and available for educational purposes.

## Author

Bank Management System - A Java learning project

---

**Note**: This is a demonstration application designed for educational purposes. For production banking systems, additional security measures, encryption, and regulatory compliance would be required.
