package com.sunbeam;

import java.util.Scanner;

enum Arithmetic{
	EXIT , ADD , SUB , MUL , DIV  
}


public class Program {

	public static void main(String[] args) {
		int index ;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter two numbers: ");
		int num1 = sc.nextInt();
		int num2 = sc.nextInt();
		int result;
		Arithmetic[] aritVal = Arithmetic.values(); 
		for(Arithmetic ar : aritVal) {
			System.out.println(ar.ordinal() + "." + ar.name());
		}
		System.out.println("Enter the option : ");
		String option = sc.next(); 
		Arithmetic choice = Arithmetic.valueOf(option); 
		switch (choice) {
		case ADD:
			result = num1 + num2;
			System.out.println("Result: " + result);
			break;
		case SUB:
			result = num1 - num2;
			System.out.println("Result: " + result);
			break;
		case MUL:
			result = num1 * num2;
			System.out.println("Result: " + result);
			break;
		case DIV:
			result = num1 / num2;
			System.out.println("Result: " + result);
			break;
		}

	}

}
