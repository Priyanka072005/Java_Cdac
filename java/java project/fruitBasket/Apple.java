package com.app.fruits;

public class Apple extends Fruit{
	
	public Apple(String color,double weight,String name) {
		super(color,weight,name);
	}
	
	@Override
	public void taste() {
		System.out.println("Sweet and Sour");
	}
	

}