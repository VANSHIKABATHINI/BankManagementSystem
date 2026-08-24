package bankmanagement;

public interface LoanProcessing {

    void applyLoan(double amount);

    void repayLoan(double amount)
            throws InsufficientBalanceException;

    void checkLoanStatus();
}