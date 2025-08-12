
public class BankAccount {

	private double balance;

	public BankAccount(double balance) {
		this.balance = balance;
	}
	
	public double withDraw(double amount) throws InSufficientException{
		if(amount > balance) {
			throw new InSufficientException(amount);
		}
		balance -= amount;
		return amount;
	}
	
}
