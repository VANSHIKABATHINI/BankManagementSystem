package bankmanagement;

public class InsufficientBalanceException extends Exception {

    /**
	 * 
	 */
	private static final long serialVersionUID = -2553414295921203922L;

	public InsufficientBalanceException(String message) {
        super(message);
    }
}