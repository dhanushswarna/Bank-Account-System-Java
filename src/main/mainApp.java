package main;

import model.*;
import service.BankService;


public class mainApp {

	public static void main(String args[]) {
		BankService service= new BankService();
		
		BankAccount acc1= new SavingsAccount(101, "Dhanush", 10000);
		BankAccount acc2= new CurrentAccount(102, "Swarna", 150000);
		
		service.addAccount(acc1);
		service.addAccount(acc2);
		
		service.showAllAccounts();
	}
}
