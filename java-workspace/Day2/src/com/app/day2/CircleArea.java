package com.app.day2;
import java.util.Scanner;
public class CircleArea {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter radius of circle:");
		int r = sc.nextInt();
		
		System.out.print("area of circle:" + 3.142*r*r);
	}

}

