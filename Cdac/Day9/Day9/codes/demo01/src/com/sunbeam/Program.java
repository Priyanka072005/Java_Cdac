package com.sunbeam;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


//Generic class with bounded type parameter 
class Box<T extends Number>{
	private T obj;

	public T getObj() {
		return obj;
	}

	public void setObj(T obj) {
		this.obj = obj;
	} 
	
}
public class Program {
	public static void main(String[] args) {
		Box<Integer> b1 = new Box<Integer>( ); 	
		b1.setObj(new Integer(11));
		Integer r1 = b1.getObj(); 
		System.out.println("r1 : "+r1);
		
		//Box<Date> b2 = new Box<Date>(); // NOT OK ( Date is not subclass of Number)  
		
		Box<Double> b3 = new Box<Double>(); 
		b3.setObj(new Double(11.33));
		Double r3 = b3.getObj(); 
		System.out.println("r3 : "+r3);
		
		Box<Integer> b4 = new Box<Integer>(); 
		//b4.setObj("123"); // Type checking at compile time 
		b4.setObj(new Integer(111));
		
		//Box<String> b5 = new Box<>(); //String is not a subclass of Number 
		//Box<Boolean> b6 = new Box<>(); // Boolean is not a subclass of Number 
		//Box<Object> b7 = new Box<>( );// Object is a super-class not a subclass  
	}
}







