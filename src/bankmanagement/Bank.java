package bankmanagement;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class Bank {

    // Composition / HAS-A relationship:
    // Bank HAS-A collection of Account objects.
    private Map<String, Account> accounts;

    private int nextAccountNumber;

    public Bank() {

        accounts = new HashMap<>();

        nextAccountNumber = 1001;

        // Load existing accounts from database
        loadAccountsFromDatabase();
    }

    // Generate unique account number
    public String generateAccountNumber() {

        return "ACC" + (nextAccountNumber++);
    }

    // Add account to Bank and database
    public void addAccount(Account account) {

        accounts.put(account.getAccountNumber(), account);

        try {

            AccountDAO dao = new AccountDAO();

            dao.saveAccount(account);

        } catch (SQLException e) {

            System.out.println(
                "Warning: Account was created in the program, "
                + "but could not be saved to the database."
            );

            System.out.println(
                "Database error: " + e.getMessage()
            );
        }
    }

    // Load accounts from MySQL
    private void loadAccountsFromDatabase() {

        try {

            AccountDAO dao = new AccountDAO();

            for (Account account : dao.getAllAccounts()) {

                accounts.put(
                    account.getAccountNumber(),
                    account
                );

                updateNextAccountNumber(
                    account.getAccountNumber()
                );
            }

            System.out.println(
                "Accounts loaded from database: "
                + accounts.size()
            );

        } catch (SQLException e) {

            System.out.println(
                "Could not load accounts from database."
            );

            System.out.println(
                "Database error: " + e.getMessage()
            );
        }
    }

    // Keep account number generation unique
    private void updateNextAccountNumber(
            String accountNumber) {

        if (accountNumber.startsWith("ACC")) {

            try {

                int number = Integer.parseInt(
                    accountNumber.substring(3)
                );

                if (number >= nextAccountNumber) {

                    nextAccountNumber = number + 1;
                }

            } catch (NumberFormatException e) {

                // Ignore account numbers that are not numeric
            }
        }
    }

    // Find account
    public Account getAccount(String accountNumber) {

        return accounts.get(accountNumber);
    }

    // List all accounts
    public void listAllAccounts() {

        if (accounts.isEmpty()) {

            System.out.println(
                "No accounts found."
            );

            return;
        }

        System.out.println(
            "\n----- All Accounts -----"
        );

        for (Account acc : accounts.values()) {

            System.out.printf(
                "%-10s %-15s %-18s Balance: %.2f%n",
                acc.getAccountNumber(),
                acc.getHolderName(),
                acc.getAccountType(),
                acc.checkBalance()
            );
        }

        System.out.println(
            "-------------------------"
        );
    }

    // Inner class
    public class BankReport {

        public void showReport() {

            System.out.println(
                "\n===== BANK REPORT ====="
            );

            System.out.println(
                "Bank Name: " + Account.BANK_NAME
            );

            System.out.println(
                "Total Accounts: "
                + accounts.size()
            );

            System.out.println(
                "Total Accounts Created: "
                + Account.getTotalAccounts()
            );

            System.out.println(
                "=======================\n"
            );
        }
    }

    // Method to create a BankReport object
    public BankReport createReport() {

        return new BankReport();
    }
}