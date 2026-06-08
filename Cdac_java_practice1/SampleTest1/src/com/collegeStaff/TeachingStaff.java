package com.collegeStaff;

public class TeachingStaff extends Staff{
	private int noOfHours;
	private double chargesPerHours;
	
	public TeachingStaff(int id, String name, int noOfHours, double chargesPerHours) {
		super(id,name);
		this.noOfHours = noOfHours;
		this.chargesPerHours = chargesPerHours;
	}

	public int getNoOfHours() {
		return noOfHours;
	}

	public void setNoOfHours(int noOfHours) throws StaffException {
		if(noOfHours<0 || noOfHours>24) {
			throw new StaffException("hours",noOfHours);
		}
		this.noOfHours = noOfHours;
	}

	public double getChargesPerHours() {
		return chargesPerHours;
	}

	public void setChargesPerHours(double chargesPerHours) throws StaffException{
		if(chargesPerHours<0) {
			throw new StaffException("Charges",chargesPerHours);
		}
		this.chargesPerHours = chargesPerHours;
	}

	@Override
	public String toString() {
		return "TeachingStaff ["+super.toString() +"noOfHours=" + noOfHours + ", chargesPerHours=" + chargesPerHours + "]";
	}
	
	 
}
