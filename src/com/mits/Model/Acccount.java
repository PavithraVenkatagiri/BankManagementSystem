package com.mits.Model;

public abstract class Acccount {
	private int customerId;
	private String name;
	private Customer customer;
	private double balance;
	public Acccount(int customerId, String name, Customer customer, double balance) {
		super();
		this.customerId = customerId;
		this.name = name;
		this.customer = customer;
		this.balance = balance;
	}
	public int getCustomerId() {
		return customerId;
	}
	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Customer getCustomer() {
		return customer;
	}
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	@Override
	public String toString() {
		return "Acccount [customerId=" + customerId + ", name=" + name + ", balance=" + balance + "]";
	}
	public void deposit(double amount) {
		balance += amount;
	}
	public abstract boolean withDraw(double amount);
	
}
