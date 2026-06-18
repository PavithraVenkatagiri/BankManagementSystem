package com.mits.Controller;
import java.util.*;

import com.mits.Model.Acccount;
import com.mits.Model.CurrentAccount;
import com.mits.Model.Customer;
import com.mits.Model.SavingsAccount;
public class BankService {
	HashMap<Integer, Customer> map = new HashMap<>();
	HashMap<Integer, Acccount> accounts = new HashMap<>();
	public void createCustomer(int id, String name) {
		Customer customer = new Customer(id, name);
		map.put(id,  customer);
		System.out.println("Customer created successfully");
	}
	public void createAccount(int c_id, int account_id, String acc_name, String acc_type, double balance) {
		if(map.containsKey(c_id)) {
			if(acc_type.equalsIgnoreCase("savings")) {
				Acccount account = new SavingsAccount(account_id, acc_name, map.get(c_id), balance);
				accounts.put(account_id, account);
				System.out.println("Savings Account Created successfully");
			}
			else {
				if(acc_type.equalsIgnoreCase("current"))
				{
					Acccount account = new CurrentAccount(account_id, acc_name, map.get(c_id), balance);
					accounts.put(account_id, account);
					System.out.println("Current Account Created successfully");
				}
				else {
					System.out.println("Invalid Account type");
				}
			}
			
		}
		else {
			System.out.println("Invalid Customer Id......");
		}
	}
	public void withDraw(int account_no, double amount) {
		if(accounts.containsKey(account_no)) {
		Acccount account = accounts.get(account_no);
		boolean status = account.withDraw(amount);
		if(status) {
			System.out.println("Withdraw successful...\n Your current balance " + account.getBalance());
		}
		else {
			System.out.println("Insufficient Balance");
		}
		}
	}
	public void deposit(int account_no, double amount) {
		if(accounts.containsKey(account_no)) {
			Acccount account = accounts.get(account_no);
			account.deposit(amount);
			System.out.println("Deposit Successful.... \n Your current balance is : " + account.getBalance() );
		}
		else {
			System.out.println("Invalid account number.....");
		}
	}
	public void viewBalance(int acc_no) {
		if(accounts.containsKey(acc_no)) {
			Acccount account = accounts.get(acc_no);
			System.out.println(" Your current balance is : " + account.getBalance() );
		}
		else {
			System.out.println("Invalid account number.....");
		}
		
	}
	public void viewAccount(int acc_no1) {
		if(accounts.containsKey(acc_no1)) {
			Acccount account = accounts.get(acc_no1);
			System.out.println(account);
		}
		else {
			System.out.println("Invalid account number.....");
		}
		
	}
	
}
	
