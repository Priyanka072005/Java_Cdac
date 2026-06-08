package com.code;

import java.util.Scanner;
public class Wrapping {
	//wrapping class
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Number:");
		//input the number
		int num=sc.nextInt();
		System.out.println("Number:"+num);	
		String binary=Integer.toBinaryString(num);
		System.out.println("Binary:"+binary);		
		String octal=Integer.toOctalString(num);
		System.out.println("octal:"+octal);
		String hexa=Integer.toHexString(num);
		System.out.println("Hexa:"+hexa);

	}

}

