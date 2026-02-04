package model;

public class SavingsAccount extends BankAccount{
	public SavingsAccount(int accountNumber, String holderName, double balance) {
		super(accountNumber,holderName,balance);
	}
	@Override
	public void calculateInterest(){
		double interest= balance*0.4;
		balance+=interest;
		System.out.println("Savings Interest added: "+ interest);
	}

}
