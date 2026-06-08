package com.sunbeam;

public class Program {
	public static <T> void swap(T a , T b) {
		T temp = a; 
		a = b; 
		b = temp; 
		System.out.println("a : " + a);
		System.out.println("b : " + b);
	}
	public static void main(String[] args) {
		//swap(10, 20); // T: Integer
		
		//swap(10.1, 11.2); // T : Double
		
		//swap("Rohan", "Ketan"); // T : String
		
		//swap(10, 11.33); // T : Number
		
		//Program.<Integer>swap(10, 11.33); // T : Integer
	}

}
