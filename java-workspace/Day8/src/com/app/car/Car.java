package com.app.car;

public class Car {
	protected double totalMilesDriven;
	protected double costPerGallon;
	protected double avgMilesPerGallon;
	protected double parkingFees;
	protected double tolls;
	
	public Car() {
		
	}
	
	public Car(double totalMilesDriven,double costPerGallon,double avgMilesPerGallon,double parkingFees,double tolls) {
		this.totalMilesDriven = totalMilesDriven;
		this.costPerGallon = costPerGallon;
		this.avgMilesPerGallon = avgMilesPerGallon;
		this.parkingFees = parkingFees;
		this.tolls = tolls;
	}
	
	public double fuelCost() {
		return (totalMilesDriven / avgMilesPerGallon)*costPerGallon;
	}
	
	public double calDrivingCost() {
		double fuelCost = fuelCost();
		
		return fuelCost + parkingFees + tolls;
	}
	
	public void displayCarDetails() {
		System.out.println("Total Miles Driven per day : "+this.totalMilesDriven);
		System.out.println("Cost per gallon of gasolin : "+this.costPerGallon);
		System.out.println("Average Miles per gallon : "+this.avgMilesPerGallon);
		System.out.println("Parking Fees per day : "+this.parkingFees);
		System.out.println("Tolls per day : "+this.tolls);

	}
	
}


