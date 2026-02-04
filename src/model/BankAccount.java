package model;

public abstract class BankAccount {
	protected int accountNumber;
	protected String holderName;
	protected double balance;
	
	public BankAccount(int accountNumber, String holderName, double balance) {
		this.accountNumber= accountNumber;
		this.holderName= holderName;
		this.balance=balance;
	}
	
	public void deposit(double amount) {
		balance+=amount;
		System.out.println("Amount Deposited: "+ balance);
	}
	
	public void withdraw(double amount) {
		if(amount< balance) {
			balance-=amount;
			System.out.println("Amount Withdrawed: "+ balance);
		}else
			
		System.out.println("InSufficient Balance");
		
	}
	public abstract void calculateInterest();
	
	public void displayDetails() {
		System.out.println("Account no: "+ accountNumber);
		System.out.println("Holder Name: "+ holderName);
		System.out.println("Balance: "+ balance);
		
	}


}