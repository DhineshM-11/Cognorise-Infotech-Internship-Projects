package model;

import java.math.BigDecimal;

public class Account {
    private int accountId;
    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private BigDecimal balance;

    public Account(int accountId, String accountNumber, String accountHolder,
                   String accountType, BigDecimal balance) {
        this.accountId = accountId;
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.accountType = accountType;
        this.balance = balance;
    }

    public int getAccountId() { return accountId; }
    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolder() { return accountHolder; }
    public String getAccountType() { return accountType; }
    public BigDecimal getBalance() { return balance; }

    public void setBalance(BigDecimal balance) { this.balance = balance; }
}
