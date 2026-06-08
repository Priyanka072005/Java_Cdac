package com.sunbeam;
// java 1.4 
class Fraction implements Comparable{
	private int n,d; 
	public Fraction() {
		// TODO Auto-generated constructor stub
	}
	public Fraction(int n, int d) {
		this.n = n;
		this.d = d;
	}
	public double value( ) {
		return n/d; 
	}
	//this = f1 
	// o = f2 
	@Override
	public int compareTo(Object o) {
		Fraction other = (Fraction) o; 
		if(this.value() == other.value())
			return 0; 
		if(this.value() > other.value()) 
			return 1; 
		else 
			return -1; 
	}
	
}
public class Program {

	public static void main(String[] args) {
		Fraction f1 = new Fraction(10, 2);  //5 
		Fraction f2 = new Fraction(20, 2);  //10
		int res = f1.compareTo(f2);
		System.out.println("res : "+res);

	}

}
