package com.sunbeam;

public class Program {

	public static void main(String[] args) {
		Shape[] arr = {
			new Rectangle(10.0, 2.0),
			new Circle(4.1),
			new Square(5.1)
		}; 
		//double totalArea = Shapes.calculateTotalArea(arr);
		double totalArea = Shape.calculateTotalArea(arr);
		System.out.println("TotalArea : "+totalArea);
		
		for(int i = 0 ; i < arr.length ; i++) {
			System.out.println("Peri : "+arr[i].calcPeri());
		}
	}

}
