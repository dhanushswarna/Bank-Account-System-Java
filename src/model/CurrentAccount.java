package model;

public class CurrentAccount extends BankAccount {
	public CurrentAccount(int accountNumber, String handlerName, double balance) {
		super(accountNumber, handlerName, balance);
	}
	@Override
	public void calculateInterest() {
		System.out.println("No interest for Current Account");
	}

}
