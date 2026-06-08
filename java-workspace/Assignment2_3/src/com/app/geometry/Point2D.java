package com.app.geometry;

public class Point2D {
	private double x;
	private double y;
	
	public Point2D(double x, double y) {
		this.x = x;
		this.y = y;
	}
	
	public String getDetails() {
		return "(" + this.x + "," + this.y +")";
	}
	
	public boolean isEqual(Point2D pt) {
		return this.x == pt.x && this.y == pt.y;
	}
	
	public double calDistance(Point2D pt) {
		return Math.sqrt(Math.pow(this.x - pt.x, 2)+Math.pow(this.y - pt.y, 2));
	}
}




