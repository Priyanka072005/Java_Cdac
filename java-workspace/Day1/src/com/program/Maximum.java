package com.program;


public class Maximum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 42;
		int b = 12;
		int c = 65;
		
		if(a>b && a>c) {
			System.out.println("a is greater");
		}else {
			if(b>c) {
				System.out.println("b is greater");
			}else {
				System.out.println("c is greater");
			}
		}
	}

}

