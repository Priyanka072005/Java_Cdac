package com.app.day2;

public class Fibonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x=1;
		int y=2;
		int n=10;
		int z;
		for(int i=0;i<n;i++) {
			System.out.println(x);
		
			z=x+y;
			x=y;
			y=z;
			
		}

	}

}

