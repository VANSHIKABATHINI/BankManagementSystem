package bankmanagement;

public interface TransactionService {

    void deposit(double amount);

    void withdraw(double amount);

    double checkBalance();

    void printStatement();

    // Default interface method
    default void logTransaction(String message) {
        System.out.println("TRANSACTION LOG: " + message);
    }
}