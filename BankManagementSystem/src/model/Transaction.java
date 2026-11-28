package model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Transaction {
    private final int transactionId;
    private final String transactionType;
    private final BigDecimal amount;
    private final Timestamp transactionDate;
    private final String description;

    public Transaction(int transactionId, String transactionType, BigDecimal amount,
                       Timestamp transactionDate, String description) {
        this.transactionId = transactionId;
        this.transactionType = transactionType;
        this.amount = amount;
        this.transactionDate = transactionDate;
        this.description = description;
    }

    public int getTransactionId() { return transactionId; }
    public String getTransactionType() { return transactionType; }
    public BigDecimal getAmount() { return amount; }
    public Timestamp getTransactionDate() { return transactionDate; }
    public String getDescription() { return description; }
}
