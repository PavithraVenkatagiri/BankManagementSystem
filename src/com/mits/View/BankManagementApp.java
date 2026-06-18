package com.mits.View;
import java.util.*;

import com.mits.Controller.BankService;
public class BankManagementApp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		BankService bank = new BankService();
		int service = 0;
		do {
			System.out.println("Select the Service\n" + 
					"1. Create Customer\n" + 
					"2. Create Account\n" + 
					"3. WithDraw\n" + 
					"4. Deposit\n" + 
					"5. View Balance\n" + 
					"6. View Account\n" + 
					"7. Exit\n");
			service = sc.nextInt();
			switch(service) {
				case 1:
					System.out.println("Enter ID");
					int id = sc.nextInt();
					System.out.println("Enter Name");
					String name = sc.next();
					bank.createCustomer(id, name);
					break;
				case 2: 
					System.out.println("Enter the customer ID ");
					int c_id = sc.nextInt();
					System.out.println("Enter the Account ID ");
					int account_id = sc.nextInt();
					System.out.println("Enter Bank Account name ");
					String acc_name = sc.next();
					System.out.println("Enter the type of Account ");
					String acc_type = sc.next();
					System.out.println("Enter Balance ");
					double balance = sc.nextDouble();
					bank.createAccount(c_id, account_id, acc_name, acc_type, balance);
					break;
				case 3:
					System.out.println("Enter the Account Number");
					int account_no1 = sc.nextInt();
					System.out.println("Enter the amount");
					double amount1 = sc.nextDouble();
					bank.withDraw(account_no1, amount1);
					break;
				case 4:
					System.out.println("Enter the Account Number");
					int account_no = sc.nextInt();
					System.out.println("Enter the amount");
					double amount = sc.nextDouble();
					bank.deposit(account_no, amount);
					break;
				case 5:
					System.out.println("Enter the Account number");
					int acc_no = sc.nextInt();
					bank.viewBalance(acc_no);
					break;
				case 6:
					System.out.println("Enter the Account number");
					int acc_no1 = sc.nextInt();
					bank.viewAccount(acc_no1);
					break;
				case 7:
					System.out.println("Thank you for using Bank Services.... \n Keep Smileing");;
					break;
				default: 
					System.out.println("Invalid Service");
					
				}
		}while(service != 7);
	}

}
