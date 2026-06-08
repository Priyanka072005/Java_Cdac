package com.string;

public class Palindrome {
	public static void main(String[] args) {
		String str = "CADAC";
		int n = str.length();
		
		for(int i=0,j=n-1; i<n; i++,j--) {
			if(str.charAt(i) != str.charAt(j)) {
				System.out.println(str + " is not a palindrome");
				return;
			}
		}
		System.out.println(str + " is Palindrome");
		
	}
}
