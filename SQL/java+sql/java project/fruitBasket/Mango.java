package com.app.fruits;

public class Mango extends Fruit{
	
	public Mango(String color,double weight,String name) {
		super(color,weight,name);
	}
	@Override
	public void taste() {
		System.out.println("Sweet");
	}
}