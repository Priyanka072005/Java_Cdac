package com.food;

public class MainCourse {
	private String type;
	private boolean isVeg;
	
	public MainCourse(String type, boolean isVeg) {
		this.type = type;
		this.isVeg = isVeg;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public boolean isVeg() {
		return isVeg;
	}

	public void setVeg(boolean isVeg) {
		this.isVeg = isVeg;
	}

	@Override
	public String toString() {
		return "MainCourse [type=" + type + ", isVeg=" + isVeg + "]";
	}
	
	
	
}
