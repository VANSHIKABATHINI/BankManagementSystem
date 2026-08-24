package bankmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AccountDAO {

    // Save an account into MySQL
    public void saveAccount(Account account) throws SQLException {

        String sql =
            "INSERT INTO accounts " +
            "(account_number, holder_name, account_type, balance, " +
            "interest_rate, min_balance, overdraft_limit, " +
            "loan_amount, loan_approved) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                 connection.prepareStatement(sql)) {

            statement.setString(
                1,
                account.getAccountNumber()
            );

            statement.setString(
                2,
                account.getHolderName()
            );

            statement.setString(
                3,
                account.getAccountType()
            );

            statement.setDouble(
                4,
                account.checkBalance()
            );

            // SavingsAccount-specific values
            double interestRate = 0;
            double minBalance = 0;

            if (account instanceof SavingsAccount) {

                SavingsAccount savings =
                    (SavingsAccount) account;

                interestRate =
                    savings.getInterestRate();

                minBalance =
                    savings.getMinBalance();
            }

            // CurrentAccount-specific values
            double overdraftLimit = 0;
            double loanAmount = 0;
            boolean loanApproved = false;

            if (account instanceof CurrentAccount) {

                CurrentAccount current =
                    (CurrentAccount) account;

                overdraftLimit =
                    current.getOverdraftLimit();

                loanAmount =
                    current.getLoanAmount();

                loanApproved =
                    current.isLoanApproved();
            }

            statement.setDouble(5, interestRate);
            statement.setDouble(6, minBalance);
            statement.setDouble(7, overdraftLimit);
            statement.setDouble(8, loanAmount);
            statement.setBoolean(9, loanApproved);

            statement.executeUpdate();

            System.out.println(
                "Account saved to database successfully."
            );
        }
    }

    // Find an account by account number
    public Account findAccount(String accountNumber)
            throws SQLException {

        String sql =
            "SELECT * FROM accounts " +
            "WHERE account_number = ?";

        try (Connection connection =
                 DBConnection.getConnection();

             PreparedStatement statement =
                 connection.prepareStatement(sql)) {

            statement.setString(1, accountNumber);

            try (ResultSet result =
                     statement.executeQuery()) {

                if (result.next()) {

                    String holderName =
                        result.getString("holder_name");

                    String accountType =
                        result.getString("account_type");

                    double balance =
                        result.getDouble("balance");

                    if (accountType.equals(
                            "Savings Account")) {

                        return new SavingsAccount(
                            accountNumber,
                            holderName,
                            balance,
                            result.getDouble(
                                "interest_rate"
                            ),
                            result.getDouble(
                                "min_balance"
                            )
                        );
                    }

                    if (accountType.equals(
                            "Current Account")) {

                        return new CurrentAccount(
                            accountNumber,
                            holderName,
                            balance,
                            result.getDouble(
                                "overdraft_limit"
                            )
                        );
                    }
                }
            }
        }

        return null;
    }

    // Get all accounts
    public List<Account> getAllAccounts()
            throws SQLException {

        List<Account> accounts =
            new ArrayList<>();

        String sql =
            "SELECT * FROM accounts";

        try (Connection connection =
                 DBConnection.getConnection();

             PreparedStatement statement =
                 connection.prepareStatement(sql);

             ResultSet result =
                 statement.executeQuery()) {

            while (result.next()) {

                String accountNumber =
                    result.getString("account_number");

                String holderName =
                    result.getString("holder_name");

                String accountType =
                    result.getString("account_type");

                double balance =
                    result.getDouble("balance");

                if (accountType.equals(
                        "Savings Account")) {

                    accounts.add(
                        new SavingsAccount(
                            accountNumber,
                            holderName,
                            balance,
                            result.getDouble(
                                "interest_rate"
                            ),
                            result.getDouble(
                                "min_balance"
                            )
                        )
                    );

                } else if (accountType.equals(
                        "Current Account")) {

                    accounts.add(
                        new CurrentAccount(
                            accountNumber,
                            holderName,
                            balance,
                            result.getDouble(
                                "overdraft_limit"
                            )
                        )
                    );
                }
            }
        }

        return accounts;
    }
 // Update an existing account in MySQL
    public void updateAccount(Account account) throws SQLException {

        String sql =
            "UPDATE accounts SET " +
            "holder_name = ?, " +
            "account_type = ?, " +
            "balance = ?, " +
            "interest_rate = ?, " +
            "min_balance = ?, " +
            "overdraft_limit = ?, " +
            "loan_amount = ?, " +
            "loan_approved = ? " +
            "WHERE account_number = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                 connection.prepareStatement(sql)) {

            statement.setString(1, account.getHolderName());
            statement.setString(2, account.getAccountType());
            statement.setDouble(3, account.checkBalance());

            double interestRate = 0;
            double minBalance = 0;

            if (account instanceof SavingsAccount) {

                SavingsAccount savings =
                        (SavingsAccount) account;

                interestRate = savings.getInterestRate();
                minBalance = savings.getMinBalance();
            }

            double overdraftLimit = 0;
            double loanAmount = 0;
            boolean loanApproved = false;

            if (account instanceof CurrentAccount) {

                CurrentAccount current =
                        (CurrentAccount) account;

                overdraftLimit = current.getOverdraftLimit();
                loanAmount = current.getLoanAmount();
                loanApproved = current.isLoanApproved();
            }

            statement.setDouble(4, interestRate);
            statement.setDouble(5, minBalance);
            statement.setDouble(6, overdraftLimit);
            statement.setDouble(7, loanAmount);
            statement.setBoolean(8, loanApproved);

            statement.setString(
                9,
                account.getAccountNumber()
            );

            statement.executeUpdate();
        }
    }
}