package com.food;
import java.util.Scanner;

public class Program {
	
	public static int menuList(Scanner sc) {
		System.out.println("1.Add mainCourse");
		System.out.println("2.Add Beverage");
		System.out.println("3.Display all main course items");
		System.out.println("5.Display all Beverages");
		System.out.println("6.Display all veg items only");
		System.out.println("7.Display only non-Alcoholic beverages");
		System.out.println("8.Display Main-Course on user given type");
		System.out.println("9.Display the count of large Alcoholic Beverages");
		return sc.nextInt();
	}
	
	public static void main(String[] main) {
		Scanner sc = new Scanner(System.in);
		
		FoodItem[] fd = new FoodItem[sc.nextInt()];

		int choice;
		while((choice = menuList(sc)) != 0) {
			switch(choice) {
			case 1 : System.out.println("Enter the name :");
					 String name = sc.next();
					 System.out.println("Enter the price : ");
					 double price = sc.nextDouble();
			}
		}
	}
}
