package bankmanagement;

import java.util.ArrayList;
import java.util.List;

/**
 * Abstract base class representing a generic bank account.
 *
 * OOP concepts used:
 * - Abstraction
 * - Encapsulation
 * - Interface implementation
 * - Static block
 * - Static method
 * - Final constant
 * - Constructor
 * - Method overriding
 */
public abstract class Account implements TransactionService {

    // Common account data
    protected String accountNumber;
    protected String holderName;
    protected double balance;
    protected List<String> transactionHistory;

    // Final constant
    protected static final String BANK_NAME = "ABC Bank";

    // Static variable
    protected static int totalAccounts = 0;

    // Static block
    static {
        System.out.println("Account class loaded.");
    }

    // Parameterized constructor
    public Account(String accountNumber, String holderName, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = initialDeposit;
        this.transactionHistory = new ArrayList<>();

        totalAccounts++;

        log("Account opened with initial deposit: " + initialDeposit);
    }

    // Common logging method
    protected void log(String entry) {
        transactionHistory.add(entry);
    }

    // Deposit
    @Override
    public void deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }

        balance += amount;
        log("Deposited: " + amount);

        System.out.println(
            "Deposit successful. New balance: " + balance
        );
    }

    // Generic withdrawal
    // Child classes can override this method
    @Override
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }

        if (amount > balance) {
            System.out.println("Insufficient balance.");
            return;
        }

        balance -= amount;
        log("Withdrew: " + amount);

        System.out.println(
            "Withdrawal successful. New balance: " + balance
        );
    }

    // Check balance
    @Override
    public double checkBalance() {
        return balance;
    }

    // Print statement
    @Override
    public void printStatement() {

        System.out.println();
        System.out.println(
            "----- Statement for " +
            accountNumber +
            " (" +
            holderName +
            ") -----"
        );

        System.out.println("Bank Name       : " + BANK_NAME);
        System.out.println("Account Type    : " + getAccountType());
        System.out.println("Current Balance : " + balance);

        System.out.println("Transactions:");

        for (String transaction : transactionHistory) {
            System.out.println("  - " + transaction);
        }

        System.out.println(
            "---------------------------------------------"
        );
    }

    // Abstract method
    public abstract String getAccountType();

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    // Static method
    public static int getTotalAccounts() {
        return totalAccounts;
    }
}