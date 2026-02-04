package service;

import model.BankAccount;
import java.util.ArrayList;

public class BankService {
	
	private ArrayList<BankAccount> accounts =new ArrayList<>();
	
	public void addAccount(BankAccount account) {
		accounts.add(account);
		System.out.println("Account craeted successfully");
		
	}
	
	public void showAllAccounts() {
		for(BankAccount acc :accounts) {
			acc.displayDetails();
			acc.calculateInterest();
			System.out.println("------------------");
		}
	}

}
