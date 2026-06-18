package com.mits.Model;

public class CurrentAccount extends Acccount{
	final double over_draft = 5000;
	public CurrentAccount(int customerId, String name, Customer customer, double balance) {
		super(customerId, name, customer, balance);
		// TODO Auto-generated constructor stub
	}
	public boolean withDraw(double amount) {
		double bal1 = getBalance();
		if(bal1 - amount >= over_draft) {
			bal1 -= amount;
			setBalance(bal1);
			return true;
		}
		else {
			return false;
		}
	}

}
