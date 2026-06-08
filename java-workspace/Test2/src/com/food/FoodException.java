package com.food;

public class FoodException {
	private String valField;
	private double valNum;
	
	
	public String getValField() {
		return valField;
	}
	
	public void setValField(String valField) {
		this.valField = valField;
	}
	
	public double getValNum() {
		return valNum;
	}
	
	public void setValNum(double valNum) {
		this.valNum = valNum;
	}
	
	@Override
	public String toString() {
		return String.format(valField, valNum);
	}

	
	
}
