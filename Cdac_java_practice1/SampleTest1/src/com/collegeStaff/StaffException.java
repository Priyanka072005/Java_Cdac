package com.collegeStaff;

public class StaffException extends Exception{
	private String validField;
	private double validNum;
	
	public StaffException(String validField, double validNum) {
		this.validField = validField;
		this.validNum = validNum;
	}

	public String getValidField() {
		return validField;
	}

	public void setValidField(String validField) {
		this.validField = validField;
	}

	public double getValidNum() {
		return validNum;
	}

	public void setValidNum(double validNum) {
		this.validNum = validNum;
	}

	@Override
	public String toString() {
	    return "Invalid value for " + validField + ": " + validNum;
	}

}
