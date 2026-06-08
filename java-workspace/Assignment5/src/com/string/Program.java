package com.string;

public class Program {
	

	public static void findDuplicate(String[] str1, String[] str2) {
		
		for(int i=0; i<str1.length;i++) {
			for(int j=0; j<str2.length;j++) {
				if(str1[i].equals(str2[j])) {
					System.out.println(str1[j]);
					break;
				}
			}
		}
	}
	public static void main(String[] args) {
		
		 String[] str1 = {"Mango", "Orange", "Apple"};
	     String[] str2 = {"Orange", "Mango", "Papaya","Apple"};
		
		System.out.println("Duplicate elements:");
        findDuplicate(str1, str2);
	}
}
