package com.app.car;
import java.util.Scanner;

public class Program extends Car{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter total Miles Driven per day : ");
		double totalMilesDriven = sc.nextDouble();
		System.out.print("Enter cost per gallon of gasolin : ");
		double costPerGallon = sc.nextDouble();
		System.out.print("Enter Average Miles Per gallon : ");
		double avgMilesPerGallon = sc.nextDouble();
		System.out.print("Enter the parking fees : ");
		double parkingFees = sc.nextDouble();
		System.out.print("Enter tolls per day : ");
		double tolls = sc.nextDouble();
		Car c1 = new Car(totalMilesDriven,costPerGallon,avgMilesPerGallon,parkingFees,tolls);
		
		c1.displayCarDetails();
		
		System.out.println("The total daily driving cost : "+c1.calDrivingCost());
		sc.close();
	}
	
	
	
}
