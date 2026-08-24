package bankmanagement;

public class SavingsAccount extends Account {

    private double interestRate;
    private double minBalance;

    // Normal constructor
    public SavingsAccount(
            String accountNumber,
            String holderName,
            double initialDeposit,
            double interestRate,
            double minBalance) {

        super(accountNumber, holderName, initialDeposit);

        this.interestRate = interestRate;
        this.minBalance = minBalance;
    }

    // Copy constructor
    public SavingsAccount(SavingsAccount other) {

        super(
            other.accountNumber,
            other.holderName,
            other.balance
        );

        this.interestRate = other.interestRate;
        this.minBalance = other.minBalance;

        this.transactionHistory =
                new java.util.ArrayList<>(
                    other.transactionHistory
                );
    }

    // Method overriding
    @Override
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println(
                "Withdrawal amount must be positive."
            );
            return;
        }

        if (balance - amount < minBalance) {
            System.out.println(
                "Withdrawal denied: minimum balance of "
                + minBalance
                + " must be maintained."
            );
            return;
        }

        balance -= amount;

        log("Withdrew: " + amount);

        System.out.println(
            "Withdrawal successful. New balance: "
            + balance
        );
    }

    // Apply normal interest
    public void applyInterest() {

        double interest =
                balance * (interestRate / 100.0);

        balance += interest;

        log(
            "Interest applied: "
            + interest
            + " at rate "
            + interestRate
            + "%"
        );

        System.out.println(
            "Interest of "
            + interest
            + " applied. New balance: "
            + balance
        );
    }

    // Method overloading
    public void applyInterest(double bonusRate) {

        double totalRate =
                interestRate + bonusRate;

        double interest =
                balance * (totalRate / 100.0);

        balance += interest;

        log(
            "Special interest applied: "
            + interest
            + " at total rate "
            + totalRate
            + "%"
        );

        System.out.println(
            "Special interest applied. New balance: "
            + balance
        );
    }

    @Override
    public String getAccountType() {
        return "Savings Account";
    }

    // Getter for database access
    public double getInterestRate() {
        return interestRate;
    }

    // Getter for database access
    public double getMinBalance() {
        return minBalance;
    }
}