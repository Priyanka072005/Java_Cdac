package com.sunbeam;

public class Program {
	
	/* 
	public static void main(String[] args) {
		StringBuffer sb = new StringBuffer(); 
		sb.append("Nilesh"); 
		sb.append(40); 
		sb.append('M'); 
		sb.append(75.45);
		
		String str = sb.toString(); 
		System.out.println(sb);
	}*/
	/* 
	public static void main(String[] args) {
		StringBuffer sb = new StringBuffer(); 
		System.out.printf("Capacity : %d length : %d\n",sb.capacity(),sb.length());//16 0 
		sb.append("0123456789"); 
		System.out.printf("Capacity : %d length : %d\n",sb.capacity(),sb.length());//16 10
		sb.append("abcdef"); 
		System.out.printf("Capacity : %d length : %d\n",sb.capacity(),sb.length());//16 16
		sb.append("ghijkl"); 
		System.out.printf("Capacity : %d length : %d\n",sb.capacity(),sb.length());//34 22 
	}*/ 
	/* 
	public static void main(String[] args) {
		// StringBuffer (since Java 1.0) is thread-safe.
		// Internally uses synchronization objects, which slow down the execution.
		// StringBuilder (since Java 5.0) is not thread-safe.
		//Not using synchronization objects, due to which it is faster than StringBuffer.
		StringBuilder sb1 = new StringBuilder("Sunbeam"); 
		sb1.reverse(); 
		String str = sb1.toString(); 
		System.out.println(str);
	}*/
	public static void main(String[] args) {
		//String s1 = "Sunbeam"; 
		//String s2 = "Sunbeam"; 
		//System.out.println("Equals : "+s1.equals(s2));
		
		String s1 = "Sunbeam"; 
		StringBuffer sb1 = new StringBuffer("Sunbeam"); 
		System.out.println("Equals : "+s1.equals(sb1.toString()));
	}
	

}
