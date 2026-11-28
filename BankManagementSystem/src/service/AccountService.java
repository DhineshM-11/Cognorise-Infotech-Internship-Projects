package service;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import dao.AccountDAO;
import model.Account;
import model.Transaction;

public class AccountService {
    private final AccountDAO accountDAO = new AccountDAO();

    public boolean createAccount(String number, String holder, String type, BigDecimal openingBalance)
            throws SQLException {
        if (number == null || number.trim().isEmpty()) throw new IllegalArgumentException("Account number is required.");
        if (holder == null || holder.trim().isEmpty()) throw new IllegalArgumentException("Account holder name is required.");
        if (type == null || type.trim().isEmpty()) throw new IllegalArgumentException("Account type is required.");
        if (openingBalance == null || openingBalance.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        return accountDAO.createAccount(new Account(0, number.trim(), holder.trim(), type, openingBalance));
    }

    public Account findAccount(String number) throws SQLException {
        if (number == null || number.trim().isEmpty()) throw new IllegalArgumentException("Enter an account number.");
        return accountDAO.getAccountByNumber(number.trim());
    }

    public List<Account> getAllAccounts() throws SQLException { return accountDAO.getAllAccounts(); }

    public boolean deposit(String number, BigDecimal amount) throws SQLException {
        validateAmount(amount);
        if (findAccount(number) == null) throw new IllegalArgumentException("Account not found.");
        return accountDAO.deposit(number.trim(), amount);
    }

    public boolean withdraw(String number, BigDecimal amount) throws SQLException {
        validateAmount(amount);
        if (findAccount(number) == null) throw new IllegalArgumentException("Account not found.");
        boolean success = accountDAO.withdraw(number.trim(), amount);
        if (!success) throw new IllegalArgumentException("Insufficient balance.");
        return true;
    }

    public List<Transaction> getTransactions(String number) throws SQLException {
        if (findAccount(number) == null) throw new IllegalArgumentException("Account not found.");
        return accountDAO.getTransactions(number.trim());
    }

    private void validateAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Amount must be greater than zero.");
    }
}
