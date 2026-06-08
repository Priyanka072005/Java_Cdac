package com.code;

import java.util.Scanner; 
public class Double{
	public static void main(String[] args) 
	{
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter first number: "); 
		if (!sc.hasNextDouble()) 
		{
			System.out.println("First input is not a valid double.");
			return; 
		}
		double num1=sc.nextDouble();
			System.out.print("Enter second number: "); 
				if (!sc.hasNextDouble())
				{ 
						System.out.println(" Second input is not a valid double.");
						return;
				}
				double num2=sc.nextDouble(); 
				double average=(num1 + num2)/2; 
				System.out.println("Average: " +average); 
				}
	
}


