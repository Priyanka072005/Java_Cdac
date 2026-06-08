package com.sunbeam;

public class Program {
	//generic method using java.lang.Object -- till Java 1.4
	public static void printObjectArray(Object[] arr) {
		for(int i = 0  ; i < arr.length ; i++) {
			//Integer ele = (Integer) arr[i]; // if ele is not a Integer then it will throw class-cast exception
			System.out.println(arr[i]);
		}
	}
	// generic method using generic type param -- since Java 5.0) 
	public static <T> void printTypedArray  (T[] arr) {
		for(int i = 0 ; i < arr.length ; i++) {
			T ele = arr[i];
			System.out.println("ele : "  + ele);
		}
	}
	//generic method using bounded generic type param -- since Java 5.0
	public static <T extends Number> void printNumberArray (T[] arr) {
		for(int i = 0 ; i < arr.length ; i++) {
			T ele = arr[i];
			System.out.println("ele : "  + ele);
		}
	}
	public static void main(String[] args) {
		/* 
		Object[] arr = {11,22,33,"44",55}; 
		printObjectArray(arr);
		
		String[] arr1 = {"Rohan" , "Ketan" , "Nitin" , "Nilesh" ,"Pratik"}; 
		printObjectArray(arr1);
		*/ 
		
		/* 
		Integer[] arr2 = {11, 22 , 33 , 44 , 55}; 
		printTypedArray(arr2);  // T : Integer 
		
		String[] arr3 = {"Rohan" , "Ketan" , "Nitin" , "Nilesh" ,"Pratik"};
		//printTypedArray(arr3); // T : String 
	
		
		Double[] arr4 = {11.33 , 22.33 , 55.55 , 66.66 , 77.77}; 
		//printTypedArray(arr4);  // T : Double
		Program.<Number>printTypedArray(arr4); // T : Number
		*/ 
		
		Integer[] arr2 = {11, 22 , 33 , 44 , 55}; 
		printNumberArray(arr2); // T : Integer  
		
		String[] arr3 = {"Rohan" , "Ketan" , "Nitin" , "Nilesh" ,"Pratik"};
		//printNumberArray(arr3);  // NOT OK 
	
		
		Double[] arr4 = {11.33 , 22.33 , 55.55 , 66.66 , 77.77}; 
		//printNumberArray(arr4); // T : Double
		Program.<Number>printTypedArray(arr4); // T : Number
	}

}
