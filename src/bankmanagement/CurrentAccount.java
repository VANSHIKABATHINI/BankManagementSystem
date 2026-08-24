package bankmanagement;

public class CurrentAccount extends Account implements LoanProcessing {

    private double overdraftLimit;
    private double loanAmount;
    private boolean loanApproved;

    // Normal constructor
    public CurrentAccount(
            String accountNumber,
            String holderName,
            double initialDeposit,
            double overdraftLimit) {

        super(accountNumber, holderName, initialDeposit);

        this.overdraftLimit = overdraftLimit;
        this.loanAmount = 0;
        this.loanApproved = false;
    }

    // Copy constructor
    public CurrentAccount(CurrentAccount other) {

        super(
            other.accountNumber,
            other.holderName,
            other.balance
        );

        this.overdraftLimit = other.overdraftLimit;
        this.loanAmount = other.loanAmount;
        this.loanApproved = other.loanApproved;

        this.transactionHistory =
                new java.util.ArrayList<>(other.transactionHistory);
    }

    // Method overriding
    @Override
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }

        if (balance - amount < -overdraftLimit) {
            System.out.println(
                "Withdrawal denied: overdraft limit of "
                + overdraftLimit
                + " exceeded."
            );
            return;
        }

        balance -= amount;

        log("Withdrew: " + amount);

        System.out.println(
            "Withdrawal successful. New balance: " + balance
        );
    }

    // Loan processing
    @Override
    public void applyLoan(double amount) {

        if (amount <= 0) {
            System.out.println("Loan amount must be positive.");
            return;
        }

        if (loanApproved) {
            System.out.println(
                "Existing loan of "
                + loanAmount
                + " must be repaid before applying for a new one."
            );
            return;
        }

        loanAmount = amount;
        loanApproved = true;
        balance += amount;

        log("Loan approved and credited: " + amount);

        System.out.println(
            "Loan of "
            + amount
            + " approved and credited to account."
        );
    }

    // Repay loan
    @Override
    public void repayLoan(double amount)
            throws InsufficientBalanceException {

        if (!loanApproved) {
            System.out.println("No active loan to repay.");
            return;
        }

        if (amount <= 0) {
            System.out.println(
                "Repayment amount must be positive."
            );
            return;
        }

        if (amount > balance) {
            throw new InsufficientBalanceException(
                "Insufficient balance to repay the loan."
            );
        }

        if (amount >= loanAmount) {

            balance -= loanAmount;

            log("Loan fully repaid: " + loanAmount);

            System.out.println("Loan fully repaid.");

            loanAmount = 0;
            loanApproved = false;

        } else {

            balance -= amount;
            loanAmount -= amount;

            log("Partial loan repayment: " + amount);

            System.out.println(
                "Partial repayment successful."
                + " Remaining loan: "
                + loanAmount
            );
        }
    }

    // Check loan status
    @Override
    public void checkLoanStatus() {

        if (loanApproved) {

            System.out.println(
                "Active loan."
                + " Outstanding amount: "
                + loanAmount
            );

        } else {

            System.out.println("No active loan.");
        }
    }

    @Override
    public String getAccountType() {
        return "Current Account";
    }
    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    public double getLoanAmount() {
        return loanAmount;
    }

    public boolean isLoanApproved() {
        return loanApproved;
    }
}