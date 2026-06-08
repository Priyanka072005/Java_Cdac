package com.app.employee;
import java.util.Scanner;

public class Program {

	public static int menuList(Scanner sc) {
		System.out.println("1.Add Employee");
		System.out.println("2.Display All Employees");
		System.out.println("3.Search Employees by Id");
		System.out.println("4.Display Employees joined in given year");
		System.out.println("5.Find Employees with maximum salary");
		System.out.println("6.Find Employees with minimum salary");
		System.out.println("7.Exit the applilation");
		int choice = sc.nextInt();
		return choice;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of employee:");
		int size = sc.nextInt();
		Employee[] emp = new Employee[size];
		
		int choice;
		int counter = 0;
		while((choice = menuList(sc)) != 7) {
			switch(choice) {
				case 1 : if(counter < emp.length) {
							 System.out.println("Enter the Employee details ->");
							 System.out.println("Enter the employee name : ");
							 String name = sc.next();
							 sc.nextLine();
							 System.out.println("Enter the employee id : ");
							 int id = sc.nextInt();
							 
							 System.out.println("Enter the date of birth (dd-mm-yyyy): ");
							 int day = sc.nextInt();
							 int month = sc.nextInt();
							 int year = sc.nextInt();
							 MyDate dob = new MyDate(day, month, year);
							 
							 System.out.println("Enter the department : ");
							 String department = sc.next();
							 sc.nextLine();
							 
							 System.out.println("Enter the Employees Salary : ");
							 double salary = sc.nextDouble();
							 
							 System.out.println("Enter the date of joining (dd-mm-yyyy) : ");
							 int bday = sc.nextInt();
							 int bmonth = sc.nextInt();
							 int byear = sc.nextInt();
							 MyDate doj = new MyDate(bday,bmonth,byear);
							 
							 
							 
							 emp[counter++] = new Employee(name,id,department,salary,dob,doj);
						 }else {
							 System.out.println("Cannot add employees. Array is full.");
						 }
					 	break;
						  
				case 2 : for(int i=0;i<counter;i++) { 
							System.out.println("Employee "+(i+1)+" -> ");
							System.out.println(emp[i].toString());
						}
						break;
						
				case 3 : System.out.println("Enter the employee id by search:");
						 int index = sc.nextInt();
						 boolean flag1 = false;
						 for(int i=0; i<counter; i++) {
							 if(index == emp[i].getId()) {
								 System.out.println(emp[i].toString());
								 flag1 = true;
							 }
							 
							 if(!flag1) {
								 System.out.println("Id not found");
							 }
						 }
						 break;
						 
				case 4 : System.out.println("Enter the year to search employee:");
						 int Eyear = sc.nextInt();
						 boolean flag2 = false;
						 for(int i=0;i<counter;i++) {
							 if(Eyear == emp[i].getDateOfJoin().getYear()) {
								 System.out.println(emp[i].toString());
								 flag2 = true;
							 }

							 if(!flag2) {
								 System.out.println("Year not found");
							 }
						 }
						 break;
						 
				case 5 : Employee maxEmployee = emp[0];
						 for(int i=1;i<counter;i++) {
							 if(emp[i].getSalary() > maxEmployee.getSalary()) {
								 maxEmployee = emp[i];
							 }
						 }
						 System.out.println("Employee With the Highest salary->");
						 System.out.println(maxEmployee.toString());
						 break;
						 
				case 6 : Employee minEmployee = emp[0];
						 for(int i=1;i<counter;i++) {
							 if(emp[i].getSalary() < minEmployee.getSalary()) {
								 minEmployee = emp[i];
							 }
						 }
						 System.out.println("Employee With the Lowest salary->");
						 System.out.println(minEmployee.toString());
						 break;
					
			}
			
		}
		System.out.println("Exit the Application");
	}


}
