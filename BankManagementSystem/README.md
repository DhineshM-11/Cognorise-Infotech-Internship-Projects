# Bank Management System (Java Swing + JDBC + MySQL)

A beginner-friendly desktop banking project with account creation, account search, deposits, withdrawals, balance viewing, and transaction history.

## Requirements
- JDK 8 or newer (JDK 17 or 21 recommended)
- MySQL Server and MySQL Workbench (optional)
- MySQL Connector/J
- Eclipse IDE (or another Java IDE)

## 1. Create the database
1. Open MySQL Workbench or the MySQL command line.
2. Run the complete script in `Database/bank_management.sql`.

## 2. Configure the database connection
Open `src/dao/DBConnection.java` and set:
- `USER` to your MySQL username
- `PASSWORD` to your MySQL password

Do not commit real credentials to a public GitHub repository. For a real application, use environment variables or a secrets manager.

## 3. Add MySQL Connector/J
Download MySQL Connector/J from:
https://dev.mysql.com/downloads/connector/j/

In Eclipse:
1. Right-click the project > Build Path > Configure Build Path.
2. Select Libraries > Classpath > Add External JARs.
3. Select the downloaded `mysql-connector-j-...jar`.
4. Apply and close.

## 4. Import and run in Eclipse
1. Create/import a Java project named `BankManagementSystem`.
2. Copy the `src` folder into the project.
3. Add the MySQL Connector/J JAR to the project build path.
4. Run `Main.java` as Java Application.

## Features
- Create account (account number must be unique)
- Search account and display current balance
- Deposit money
- Withdraw money (prevents overdraft)
- View all accounts
- View transaction history
- Uses `BigDecimal` for monetary values
- Uses `PreparedStatement` for SQL parameters
- Uses a service layer for validation
- Deposit/withdraw and transaction record are committed together in a database transaction

## Project structure
```text
BankManagementSystem/
├── src/
│   ├── Main.java
│   ├── model/
│   │   ├── Account.java
│   │   └── Transaction.java
│   ├── dao/
│   │   ├── DBConnection.java
│   │   └── AccountDAO.java
│   ├── service/
│   │   └── AccountService.java
│   └── ui/
│       └── DashboardFrame.java
├── Database/
│   └── bank_management.sql
└── README.md
```

## Notes
- This is an educational local desktop project, not production banking software.
- It intentionally does not include real customer authentication, encryption, audit controls, or regulatory safeguards.
- There is no delete-account button because transaction history should not be casually deleted and the schema uses a foreign key.
