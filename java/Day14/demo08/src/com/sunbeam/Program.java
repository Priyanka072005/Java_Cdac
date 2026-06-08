package com.sunbeam;

//local class in non-static method -- behaves like non-static member class
//object can be created only with object of outer class.
//can access static members of outer class directly or with ClassName.
//can access non-static members of outer class directly (this) or "Outer.this".
class Outer{
	static int outerField1 = 10; 
	int outerField2 = 20;
	int field = 30;
	
	class Inner{
		final static int innerField1 = 40; 
		int innerField2 = 50;
		final static int field = 60;
		
		public void display( ) {
			//System.out.println("Outerfield1 : "+outerField1); //10
			//System.out.println("Outerfield1 : "+outerField2); //20
			//System.out.println("Outerfield1 : "+Outer.this.field); //30
			
			System.out.println("innerField1 : "+innerField1); //40
			System.out.println("innerField1 : "+innerField2); //50
			System.out.println("innerField1 : "+field); //60
		}
	}
}

public class Program {

	public static void main(String[] args) {
		Outer outer = new Outer(); 
		Outer.Inner inObj = outer.new Inner(); 
		inObj.display();
	}

}
