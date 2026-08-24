package bankmanagement;

public class DBInsertTest {

    public static void main(String[] args) {

        Bank bank = new Bank();

        System.out.println("\nAccounts currently in Bank:");

        bank.listAllAccounts();
    }
}