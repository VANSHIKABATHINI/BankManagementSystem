package bankmanagement;

import java.util.InputMismatchException;
import java.util.Scanner;

public class BankingSystem {

    // Static members
    private static Bank bank = new Bank();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("       WELCOME TO BANK SYSTEM");
        System.out.println("======================================");

        boolean running = true;

        while (running) {

            printMenu();

            int choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    createSavingsAccount();
                    break;

                case 2:
                    createCurrentAccount();
                    break;

                case 3:
                    deposit();
                    break;

                case 4:
                    withdraw();
                    break;

                case 5:
                    checkBalance();
                    break;

                case 6:
                    printStatement();
                    break;

                case 7:
                    applyLoan();
                    break;

                case 8:
                    repayLoan();
                    break;

                case 9:
                    checkLoanStatus();
                    break;

                case 10:
                    applyInterest();
                    break;

                case 11:
                    bank.listAllAccounts();
                    break;

                case 12:
                    showBankReport();
                    break;

                case 13:
                    showTotalAccounts();
                    break;

                case 14:
                    demonstrateCopyConstructor();
                    break;

                case 0:
                    running = false;
                    System.out.println(
                        "Thank you for using Bank System. Goodbye!"
                    );
                    break;

                default:
                    System.out.println(
                        "Invalid choice. Please try again."
                    );
            }
        }

        sc.close();
    }

    // Static method
    private static void printMenu() {

        System.out.println();
        System.out.println("============ MAIN MENU ============");
        System.out.println("1.  Create Savings Account");
        System.out.println("2.  Create Current Account");
        System.out.println("3.  Deposit");
        System.out.println("4.  Withdraw");
        System.out.println("5.  Check Balance");
        System.out.println("6.  Print Statement");
        System.out.println("7.  Apply for Loan");
        System.out.println("8.  Repay Loan");
        System.out.println("9.  Check Loan Status");
        System.out.println("10. Apply Interest");
        System.out.println("11. List All Accounts");
        System.out.println("12. Show Bank Report");
        System.out.println("13. Show Total Accounts");
        System.out.println("14. Demonstrate Copy Constructor");
        System.out.println("0.  Exit");
        System.out.println("====================================");
    }

    // Create Savings Account
    private static void createSavingsAccount() {

        System.out.print("Enter holder name: ");
        String name = sc.nextLine();

        double initial =
            readDouble("Enter initial deposit: ");

        double rate =
            readDouble("Enter annual interest rate (%): ");

        double minBalance =
            readDouble("Enter minimum balance required: ");

        String accNo =
            bank.generateAccountNumber();

        SavingsAccount acc =
            new SavingsAccount(
                accNo,
                name,
                initial,
                rate,
                minBalance
            );

        bank.addAccount(acc);

        System.out.println(
            "Savings Account created successfully."
        );

        System.out.println(
            "Account Number: " + accNo
        );
    }

    // Create Current Account
    private static void createCurrentAccount() {

        System.out.print("Enter holder name: ");
        String name = sc.nextLine();

        double initial =
            readDouble("Enter initial deposit: ");

        double overdraft =
            readDouble("Enter overdraft limit: ");

        String accNo =
            bank.generateAccountNumber();

        CurrentAccount acc =
            new CurrentAccount(
                accNo,
                name,
                initial,
                overdraft
            );

        bank.addAccount(acc);

        System.out.println(
            "Current Account created successfully."
        );

        System.out.println(
            "Account Number: " + accNo
        );
    }

    // Overloaded method 1
    private static Account findAccount() {

        System.out.print("Enter account number: ");

        String accNo = sc.nextLine();

        return findAccount(accNo);
    }

    // Overloaded method 2
    private static Account findAccount(String accountNumber) {

        Account acc =
            bank.getAccount(accountNumber);

        if (acc == null) {
            System.out.println("Account not found.");
        }

        return acc;
    }

    // Deposit
    private static void deposit() {

        Account acc = findAccount();

        if (acc == null) {
            return;
        }

        double amount =
            readDouble("Enter deposit amount: ");

        acc.deposit(amount);
        
        updateDatabase(acc);
    }

    // Withdrawal
    private static void withdraw() {

        Account acc = findAccount();

        if (acc == null) {
            return;
        }

        double amount =
            readDouble("Enter withdrawal amount: ");

        acc.withdraw(amount);
        

        updateDatabase(acc);
    }

    // Check balance
    private static void checkBalance() {

        Account acc = findAccount();

        if (acc == null) {
            return;
        }

        System.out.println(
            "Current Balance: "
            + acc.checkBalance()
        );
    }

    // Print statement
    private static void printStatement() {

        Account acc = findAccount();

        if (acc == null) {
            return;
        }

        acc.printStatement();
    }

    // Apply loan
    private static void applyLoan() {

        Account acc = findAccount();

        if (acc == null) {
            return;
        }

        if (!(acc instanceof CurrentAccount)) {

            System.out.println(
                "Loans are available only for Current Accounts."
            );

            return;
        }

        double amount =
            readDouble("Enter loan amount: ");

        CurrentAccount currentAccount =
            (CurrentAccount) acc;

        currentAccount.applyLoan(amount);
        

        updateDatabase(acc);
    }

    // Repay loan
    private static void repayLoan() {

        Account acc = findAccount();

        if (acc == null) {
            return;
        }

        if (!(acc instanceof CurrentAccount)) {

            System.out.println(
                "Loans are available only for Current Accounts."
            );

            return;
        }

        double amount =
            readDouble("Enter repayment amount: ");

        CurrentAccount currentAccount =
            (CurrentAccount) acc;

        try {

            currentAccount.repayLoan(amount);

            updateDatabase(acc);

        } catch (InsufficientBalanceException e) {

            System.out.println(
                "ERROR: " + e.getMessage()
            );
        }
    }
    // Check loan status
    private static void checkLoanStatus() {

        Account acc = findAccount();

        if (acc == null) {
            return;
        }

        if (!(acc instanceof CurrentAccount)) {

            System.out.println(
                "Loan status is available only for Current Accounts."
            );

            return;
        }

        CurrentAccount currentAccount =
            (CurrentAccount) acc;

        currentAccount.checkLoanStatus();
    }

    // Apply interest
    private static void applyInterest() {

        Account acc = findAccount();

        if (acc == null) {
            return;
        }

        if (!(acc instanceof SavingsAccount)) {

            System.out.println(
                "Interest applies only to Savings Accounts."
            );

            return;
        }

        SavingsAccount savingsAccount =
            (SavingsAccount) acc;

        System.out.println(
            "1. Normal Interest"
        );

        System.out.println(
            "2. Interest with Bonus Rate"
        );

        int choice =
            readInt("Choose option: ");

        if (choice == 1) {

            // Calls applyInterest()
            savingsAccount.applyInterest();

            // Save new balance to MySQL
            updateDatabase(acc);

        } else if (choice == 2) {

            double bonus =
                readDouble("Enter bonus rate (%): ");

            // Calls overloaded method
            savingsAccount.applyInterest(bonus);

            // Save new balance to MySQL
            updateDatabase(acc);

        } else {

            System.out.println("Invalid choice.");
        }
    }
    

    // Bank report
    private static void showBankReport() {

        Bank.BankReport report =
            bank.createReport();

        report.showReport();
    }

    // Static method demonstration
    private static void showTotalAccounts() {

        System.out.println(
            "Total accounts created: "
            + Account.getTotalAccounts()
        );
    }

    // Copy constructor demonstration
    private static void demonstrateCopyConstructor() {

        Account acc = findAccount();

        if (acc == null) {
            return;
        }

        if (acc instanceof SavingsAccount) {

            SavingsAccount original =
                (SavingsAccount) acc;

            SavingsAccount copy =
                new SavingsAccount(original);

            System.out.println(
                "\nCopy created successfully!"
            );

            System.out.println(
                "Original Account: "
                + original.getAccountNumber()
            );

            System.out.println(
                "Copied Account: "
                + copy.getAccountNumber()
            );

            System.out.println(
                "Copied Holder: "
                + copy.getHolderName()
            );

            System.out.println(
                "Copied Balance: "
                + copy.checkBalance()
            );

        } else if (acc instanceof CurrentAccount) {

            CurrentAccount original =
                (CurrentAccount) acc;

            CurrentAccount copy =
                new CurrentAccount(original);

            System.out.println(
                "\nCopy created successfully!"
            );

            System.out.println(
                "Original Account: "
                + original.getAccountNumber()
            );

            System.out.println(
                "Copied Account: "
                + copy.getAccountNumber()
            );

            System.out.println(
                "Copied Holder: "
                + copy.getHolderName()
            );

            System.out.println(
                "Copied Balance: "
                + copy.checkBalance()
            );
        }
    }

    // Exception handling for integer input
    private static int readInt(String prompt) {

        while (true) {

            try {

                System.out.print(prompt);

                int value = sc.nextInt();

                sc.nextLine();

                return value;

            } catch (InputMismatchException e) {

                System.out.println(
                    "Invalid input. Please enter a number."
                );

                sc.nextLine();
            }
        }
    }

    // Exception handling for double input
    private static double readDouble(String prompt) {

        while (true) {

            try {

                System.out.print(prompt);

                double value = sc.nextDouble();

                sc.nextLine();

                return value;

            } catch (InputMismatchException e) {

                System.out.println(
                    "Invalid input. Please enter a number."
                );

                sc.nextLine();
            }
        }
    }
 // Save the latest account changes to MySQL
    private static void updateDatabase(Account account) {

        try {

            AccountDAO dao = new AccountDAO();

            dao.updateAccount(account);

            System.out.println(
                "Database updated successfully."
            );

        } catch (Exception e) {

            System.out.println(
                "Warning: Could not update database."
            );

            System.out.println(
                "Database error: " + e.getMessage()
            );
        }
    }
}