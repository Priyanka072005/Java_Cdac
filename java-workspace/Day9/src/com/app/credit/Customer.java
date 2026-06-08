package com.app.credit;

import java.util.Scanner;

public class Customer {
	protected int accNumber;
	protected int beginBalance;
	protected int totalItemsCharge;
	protected int totalCredit;
	protected int creditLimit;
	
	
	public Customer(int accNumber,int beginBalance,int totalItemsCharge,int totalCredit,int creditLimit) {
		this.accNumber = accNumber;
		this.beginBalance = beginBalance;
		this.totalItemsCharge = totalItemsCharge;
		this.totalCredit = totalCredit;
		this.creditLimit = creditLimit;
	}
	
	
	public void displayDetails() {
		System.out.println("Account Number : "+accNumber);
		System.out.println("Total balance at beginning of month: "+beginBalance);
		System.out.println("Total of all items charged : "+totalItemsCharge);
		System.out.println("Total Credits applied to : "+totalCredit);
		System.out.println("Allowed Credit Limit : "+creditLimit);

	}
	
	public int newBalance() {
		return this.beginBalance + this.totalItemsCharge- this.totalCredit;
		
	}
}
