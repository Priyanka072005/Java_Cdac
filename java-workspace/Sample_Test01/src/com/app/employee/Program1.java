//package com.app.employee;
//
//import java.util.InputMismatchException;
//import java.util.Scanner;
//public class Program1{
//	public static void main(String[] args) {
//	    Scanner sc = new Scanner(System.in);
//	    System.out.print("Enter number of employees: ");
//	    int size = 0;
//	
//	    try {
//	        size = sc.nextInt();
//	        if (size <= 0) {
//	            System.out.println("Size must be positive. Exiting.");
//	            return;
//	        }
//	    } catch (InputMismatchException e) {
//	        System.out.println("Invalid input for size. Exiting.");
//	        return;
//	    }
//	
//	    Person[] emp = new Person[size]; // upcasting
//	    int count = 0;
//	    int choice;
//	
//	    while (true) {
//	        try {
//	            choice = menuList(sc);
//	            switch (choice) {
//	                case 1:
//	                    if (count < emp.length) {
//	                        System.out.print("Enter name: ");
//	                        String name = sc.next();
//	                        System.out.print("Enter ID: ");
//	                        int id = sc.nextInt();
//	
//	                        System.out.print("Enter DOB (dd mm yyyy): ");
//	                        MyDate dob = new MyDate(sc.nextInt(), sc.nextInt(), sc.nextInt());
//	
//	                        System.out.print("Enter Department: ");
//	                        String dept = sc.next();
//	
//	                        System.out.print("Enter Salary: ");
//	                        double salary = sc.nextDouble();
//	
//	                        System.out.print("Enter DOJ (dd mm yyyy): ");
//	                        MyDate doj = new MyDate(sc.nextInt(), sc.nextInt(), sc.nextInt());
//	
//	                        emp[count++] = new Employee(name, id, dept, salary, dob, doj); // upcasting
//	                    } else {
//	                        System.out.println("Cannot add more employees. Array is full.");
//	                    }
//	                    break;b
//	
//	                case 2:
//	                    for (int i = 0; i < count; i++)
//	                         emp[i].printDetails(); // polymorphic call
//	                    break;
//	
//	                case 3:
//	                    System.out.print("Enter ID to search: ");
//	                    int searchId = sc.nextInt();
//	                    boolean found = false;
//	                    for (int i = 0; i < count; i++) {
//	                        if (emp[i] instanceof Employee e && e.getId() == searchId) {
//	                            e.printDetails();
//	                            found = true;
//	                        }
//	                    }
//	                    if (!found)
//	                        System.out.println("Employee not found with ID: " + searchId);
//	                    break;
//	
//	                case 4:
//	                    System.out.print("Enter joining year to search: ");
//	                    int year = sc.nextInt();
//	                    boolean foundYear = false;
//	                    for (int i = 0; i < count; i++) {
//	                        if (emp[i] instanceof Employee e && e.getDateOfJoin().getYear() == year) {
//	                            e.printDetails();
//	                            foundYear = true;
//	                        }
//	                    }
//	                    if (!foundYear)
//	                        System.out.println("No employee joined in year: " + year);
//	                    break;
//	
//	                case 5:
//	                    if (count == 0) {
//	                        System.out.println("No employees to compare.");
//	                        break;
//	                    }
//	                    Employee max = (Employee) emp[0];
//	                    for (int i = 1; i < count; i++) {
//	                        if (emp[i] instanceof Employee e && e.getSalary() > max.getSalary()) {
//	                            max = e;
//	                        }
//	                    }
//	                    System.out.println("Employee with highest salary:");
//	                    max.printDetails();
//	                    break;
//	
//	                case 6:
//	                    if (count == 0) {
//	                        System.out.println("No employees to compare.");
//	                        break;
//	                    }
//	                    Employee min = (Employee) emp[0];
//	                    for (int i = 1; i < count; i++) {
//	                        if (emp[i] instanceof Employee e && e.getSalary() < min.getSalary()) {
//	                            min = e;
//	                        }
//	                    }
//	                    System.out.println("Employee with lowest salary:");
//	                    min.printDetails();
//	                    break;
//	
//	                case 7:
//	                    System.out.println("Exiting Application...");
//	                    return;
//	
//	                default:
//	                    System.out.println("Invalid choice. Try again.");
//	            }
//	        } catch (InputMismatchException e) {
//	            System.out.println("Invalid input type. Please enter numbers where required.");
//	            sc.nextLine(); // clear the invalid input
//	        } catch (ArrayIndexOutOfBoundsException e) {
//	            System.out.println("Array access error: " + e.getMessage());
//	        } catch (Exception e) {
//	            System.out.println("Unexpected error: " + e.getMessage());
//	        }
//	    }
//	}
//
//	private static int menuList(Scanner sc) {
//		// TODO Auto-generated method stub
//		return 0;
//	}
//}