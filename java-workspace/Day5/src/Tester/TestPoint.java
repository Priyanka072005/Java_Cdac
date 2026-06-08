package Tester;

import com.app.geometry.Point2D;
import java.util.Scanner;
public class TestPoint {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("ENter x and y for point1:");
		double x1 = sc.nextDouble();
		double y1 = sc.nextDouble();
		Point2D pt1 = new Point2D(x1,y1);
		
		System.out.println("ENter x and y for point2:");
		double x2 = sc.nextDouble();
		double y2 = sc.nextDouble();
		Point2D pt2 = new Point2D(x2,y2);
		
		pt1.getDetails();
		pt2.getDetails();
		
		if(pt1.isEqual(pt2)) {
			System.out.println("Given Points are at the same location");
		}else {
			System.out.println("Points are at different location");
			System.out.printf("the distance from two points is:%.2f",pt1.calDistance(pt2));
		}
	}
}


