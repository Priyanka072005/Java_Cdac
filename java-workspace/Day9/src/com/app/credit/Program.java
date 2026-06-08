package com.app.credit;
import java.util.Scanner;
public class Program {

	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number of Customers:");
		Customer[] cust = new Customer[sc.nextInt()];
		
		System.out.println("Enter the customer details:");
		
		
		int counter = 0;
		
		int accNumber;
		int beginBalance;
		int totalItemsCharge;
		int totalCredit;
		int creditLimit;
		
		for(int i=0; i<cust.length; i++) {
			System.out.println("Customer "+(i+1)+"-> ");
			System.out.println("Enetr the Account Number:");
			accNumber = sc.nextInt();
			System.out.println("Enetr the Balance:");
			beginBalance  = sc.nextInt();
			System.out.println("Enetr the Total Items charged:");
			totalItemsCharge = sc.nextInt();
			System.out.println("Enetr the Total credit applied:");
			totalCredit = sc.nextInt();
			System.out.println("Enetr the Credit Limit:");
			creditLimit = sc.nextInt();
			
			
			cust[counter++] = new Customer(accNumber,beginBalance,totalItemsCharge,totalCredit,creditLimit);
			
		}
		
		int newBalance = 0;
		
		for(int i=0; i<cust.length; i++) {
			
			newBalance = cust[i].newBalance();
			System.out.println("New Balance of customer "+(i+1)+"->"+newBalance);
			if(newBalance > cust[i].creditLimit) {
				System.out.println("Credit limit Exceeded!!");
			}
		}
		
		
		
		
		
	}
//	sc.close();

}
