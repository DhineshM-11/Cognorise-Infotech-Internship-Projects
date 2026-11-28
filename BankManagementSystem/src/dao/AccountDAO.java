package dao;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Account;
import model.Transaction;

public class AccountDAO {

    public boolean createAccount(Account account) throws SQLException {
        String sql = "INSERT INTO accounts (account_number, account_holder, account_type, balance) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, account.getAccountNumber());
            ps.setString(2, account.getAccountHolder());
            ps.setString(3, account.getAccountType());
            ps.setBigDecimal(4, account.getBalance());
            return ps.executeUpdate() == 1;
        }
    }

    public Account getAccountByNumber(String accountNumber) throws SQLException {
        String sql = "SELECT account_id, account_number, account_holder, account_type, balance FROM accounts WHERE account_number = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, accountNumber);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Account(rs.getInt("account_id"), rs.getString("account_number"),
                            rs.getString("account_holder"), rs.getString("account_type"),
                            rs.getBigDecimal("balance"));
                }
            }
        }
        return null;
    }

    public List<Account> getAllAccounts() throws SQLException {
        List<Account> accounts = new ArrayList<>();
        String sql = "SELECT account_id, account_number, account_holder, account_type, balance FROM accounts ORDER BY account_id DESC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                accounts.add(new Account(rs.getInt("account_id"), rs.getString("account_number"),
                        rs.getString("account_holder"), rs.getString("account_type"),
                        rs.getBigDecimal("balance")));
            }
        }
        return accounts;
    }

    public boolean deposit(String accountNumber, BigDecimal amount) throws SQLException {
        return changeBalance(accountNumber, amount, "DEPOSIT");
    }

    public boolean withdraw(String accountNumber, BigDecimal amount) throws SQLException {
        return changeBalance(accountNumber, amount.negate(), "WITHDRAW");
    }

    private boolean changeBalance(String accountNumber, BigDecimal change, String type) throws SQLException {
        String updateSql = type.equals("WITHDRAW")
                ? "UPDATE accounts SET balance = balance - ? WHERE account_number = ? AND balance >= ?"
                : "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";
        String transactionSql = "INSERT INTO transactions (account_number, transaction_type, amount, description) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try (PreparedStatement update = con.prepareStatement(updateSql)) {
                BigDecimal amount = change.abs();
                update.setBigDecimal(1, amount);
                update.setString(2, accountNumber);
                if (type.equals("WITHDRAW")) update.setBigDecimal(3, amount);
                int changed = update.executeUpdate();
                if (changed != 1) {
                    con.rollback();
                    return false;
                }
                try (PreparedStatement insert = con.prepareStatement(transactionSql)) {
                    insert.setString(1, accountNumber);
                    insert.setString(2, type);
                    insert.setBigDecimal(3, amount);
                    insert.setString(4, type.equals("DEPOSIT") ? "Cash deposit" : "Cash withdrawal");
                    insert.executeUpdate();
                }
                con.commit();
                return true;
            } catch (SQLException ex) {
                con.rollback();
                throw ex;
            } finally {
                con.setAutoCommit(true);
            }
        }
    }

    public List<Transaction> getTransactions(String accountNumber) throws SQLException {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT transaction_id, transaction_type, amount, transaction_date, description FROM transactions WHERE account_number = ? ORDER BY transaction_date DESC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, accountNumber);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    transactions.add(new Transaction(rs.getInt("transaction_id"),
                            rs.getString("transaction_type"), rs.getBigDecimal("amount"),
                            rs.getTimestamp("transaction_date"), rs.getString("description")));
                }
            }
        }
        return transactions;
    }
}
