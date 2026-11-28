package ui;

import java.awt.*;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Account;
import model.Transaction;
import service.AccountService;

public class DashboardFrame extends JFrame {
    private final AccountService service = new AccountService();
    private final JTextField numberField = new JTextField(15);
    private final JTextField holderField = new JTextField(15);
    private final JComboBox<String> typeBox = new JComboBox<>(new String[]{"Savings", "Current"});
    private final JTextField openingField = new JTextField("0.00", 15);
    private final JTextField amountField = new JTextField(12);
    private final JLabel status = new JLabel("Ready");
    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"Account No.", "Holder", "Type", "Balance"}, 0) {
        public boolean isCellEditable(int row, int column) { return false; }
    };
    private final JTable accountTable = new JTable(tableModel);

    public DashboardFrame() {
        super("Bank Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel("Bank Management System", SwingConstants.CENTER);
        heading.setFont(new Font("SansSerif", Font.BOLD, 24));
        add(heading, BorderLayout.NORTH);

        JPanel left = new JPanel(new GridBagLayout());
        left.setBorder(BorderFactory.createTitledBorder("Account Operations"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 5, 5, 5);
        c.fill = GridBagConstraints.HORIZONTAL;
        addField(left, c, 0, "Account number:", numberField);
        addField(left, c, 1, "Holder name:", holderField);
        addField(left, c, 2, "Account type:", typeBox);
        addField(left, c, 3, "Opening balance:", openingField);
        JButton createButton = new JButton("Create Account");
        c.gridx = 0; c.gridy = 4; c.gridwidth = 2;
        left.add(createButton, c);
        addField(left, c, 5, "Transaction amount:", amountField);

        JButton depositButton = new JButton("Deposit");
        JButton withdrawButton = new JButton("Withdraw");
        JButton searchButton = new JButton("Search Account");
        JButton historyButton = new JButton("Transaction History");
        JButton refreshButton = new JButton("Refresh Accounts");
        JPanel buttons = new JPanel(new GridLayout(0, 1, 5, 5));
        buttons.add(depositButton); buttons.add(withdrawButton);
        buttons.add(searchButton); buttons.add(historyButton); buttons.add(refreshButton);
        c.gridx = 0; c.gridy = 6; c.gridwidth = 2;
        left.add(buttons, c);
        add(left, BorderLayout.WEST);

        accountTable.setRowHeight(24);
        add(new JScrollPane(accountTable), BorderLayout.CENTER);
        status.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        add(status, BorderLayout.SOUTH);

        createButton.addActionListener(e -> createAccount());
        depositButton.addActionListener(e -> transaction(true));
        withdrawButton.addActionListener(e -> transaction(false));
        searchButton.addActionListener(e -> searchAccount());
        historyButton.addActionListener(e -> showHistory());
        refreshButton.addActionListener(e -> refreshAccounts());

        refreshAccounts();
    }

    private void addField(JPanel panel, GridBagConstraints c, int row, String label, java.awt.Component field) {
        c.gridwidth = 1; c.gridy = row; c.gridx = 0;
        panel.add(new JLabel(label), c);
        c.gridx = 1;
        panel.add(field, c);
    }

    private void createAccount() {
        try {
            BigDecimal opening = new BigDecimal(openingField.getText().trim());
            boolean created = service.createAccount(numberField.getText(), holderField.getText(),
                    (String) typeBox.getSelectedItem(), opening);
            if (created) {
                status.setText("Account created successfully.");
                JOptionPane.showMessageDialog(this, "Account created successfully.");
                refreshAccounts();
                clearInputs();
            }
        } catch (NumberFormatException ex) {
            showError("Enter a valid opening balance.");
        } catch (Exception ex) { showError(ex.getMessage()); }
    }

    private void transaction(boolean isDeposit) {
        try {
            BigDecimal amount = new BigDecimal(amountField.getText().trim());
            String number = numberField.getText().trim();
            boolean success = isDeposit ? service.deposit(number, amount) : service.withdraw(number, amount);
            if (success) {
                status.setText(isDeposit ? "Deposit completed." : "Withdrawal completed.");
                JOptionPane.showMessageDialog(this, isDeposit ? "Deposit successful." : "Withdrawal successful.");
                refreshAccounts();
                searchAccount();
            }
        } catch (NumberFormatException ex) {
            showError("Enter a valid transaction amount.");
        } catch (Exception ex) { showError(ex.getMessage()); }
    }

    private void searchAccount() {
        try {
            Account account = service.findAccount(numberField.getText());
            if (account == null) {
                JOptionPane.showMessageDialog(this, "Account not found.");
                return;
            }
            holderField.setText(account.getAccountHolder());
            typeBox.setSelectedItem(account.getAccountType());
            openingField.setText(account.getBalance().toPlainString());
            status.setText("Account found. Current balance: " + account.getBalance());
        } catch (Exception ex) { showError(ex.getMessage()); }
    }

    private void refreshAccounts() {
        try {
            tableModel.setRowCount(0);
            List<Account> accounts = service.getAllAccounts();
            for (Account a : accounts) {
                tableModel.addRow(new Object[]{a.getAccountNumber(), a.getAccountHolder(),
                        a.getAccountType(), a.getBalance()});
            }
            status.setText("Loaded " + accounts.size() + " account(s).");
        } catch (Exception ex) { showError(ex.getMessage()); }
    }

    private void showHistory() {
        try {
            List<Transaction> transactions = service.getTransactions(numberField.getText());
            String[] columns = {"ID", "Type", "Amount", "Date", "Description"};
            DefaultTableModel model = new DefaultTableModel(columns, 0) {
                public boolean isCellEditable(int row, int column) { return false; }
            };
            for (Transaction t : transactions) {
                model.addRow(new Object[]{t.getTransactionId(), t.getTransactionType(),
                        t.getAmount(), t.getTransactionDate(), t.getDescription()});
            }
            JTable historyTable = new JTable(model);
            historyTable.setAutoCreateRowSorter(true);
            JScrollPane pane = new JScrollPane(historyTable);
            pane.setPreferredSize(new Dimension(650, 300));
            JOptionPane.showMessageDialog(this, pane, "Transaction History", JOptionPane.PLAIN_MESSAGE);
        } catch (Exception ex) { showError(ex.getMessage()); }
    }

    private void clearInputs() {
        numberField.setText("");
        holderField.setText("");
        openingField.setText("0.00");
        amountField.setText("");
    }

    private void showError(String message) {
        String safe = (message == null || message.trim().isEmpty()) ? "Something went wrong." : message;
        status.setText(safe);
        JOptionPane.showMessageDialog(this, safe, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
