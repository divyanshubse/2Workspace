
public class InSufficientException extends Exception{

	private double amount;
	
	public InSufficientException(double amount) {
		super("In sufficient balance");
		this.amount=amount;
	}
	
	public double getAmount() {
		return amount;
	}
}
