package com.app.fruits;

public class Orange extends Fruit{
	
	public Orange(String color,double weight,String name) {
		super(color,weight,name);
	}
	
	@Override
	public void taste() {
		System.out.println("Sour");
	}
	
	
}