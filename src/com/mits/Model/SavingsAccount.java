package com.mits.Model;

public class SavingsAccount extends Acccount {
	final double MINIMUM_BALANCE = 1000;

	public SavingsAccount(int customerId, String name, Customer customer, double balance) {
		super(customerId, name, customer, balance);
		// TODO Auto-generated constructor stub
	}
	@Override
	public boolean withDraw(double amount) {
		double bal = getBalance();
		if((bal - amount) >= MINIMUM_BALANCE) {
			bal -= amount;
			setBalance(bal);
			return true;
		}
		else {
			return false;
		}
	}

}
