package com.food;

public class FoodItem {
	private String name;
	private double price;
	
	public FoodItem(String name, double price) {
		this.name = name;
		this.price = price;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) throws FoodException{
		if(price<0) {
			throw new FoodException("Price : ", price);
		}
		this.price = price;
	}

	@Override
	public String toString() {
		return "FoodItem [name=" + name + ", price=" + price + "]";
	}
	
	
}
