package com.practice;

import java.util.Scanner;

public class Program {

    public static int menuList(Scanner sc) {
        System.out.println("\n1. Add Employee");
        System.out.println("2. Display All Employees");
        System.out.println("3. Search Employee by ID");
        System.out.println("4. Display Employees by Join Year");
        System.out.println("5. Max Salary Employee");
        System.out.println("6. Min Salary Employee");
        System.out.println("7. Exit");
        return sc.nextInt();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of employees: ");
        int size = sc.nextInt();
        Person[] emp = new Person[size]; // ✅ Upcasting
        int count = 0;
        int choice;

        while ((choice = menuList(sc)) != 7) {
            switch (choice) {
                case 1:
                	if(count < emp.length) {
                    System.out.print("Enter name: ");
                    String name = sc.next();
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter DOB (dd mm yyyy): ");
                    MyDate dob = new MyDate(sc.nextInt(), sc.nextInt(), sc.nextInt());
                    System.out.print("Enter Department: ");
                    String dept = sc.next();
                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();
                    System.out.print("Enter DOJ (dd mm yyyy): ");
                    MyDate doj = new MyDate(sc.nextInt(), sc.nextInt(), sc.nextInt());

                    emp[count++] = new Employee(name, id, dept, salary, dob, doj); // Upcasting
                	}else {
                		System.out.println("Cannot add employees. Array is full.");                	}
                    break;

                case 2:
                    for (int i = 0; i < count; i++) {
                        emp[i].printDetails(); 
                    }
                    break;

                case 3:
                    System.out.print("Enter ID to search: ");
                    int searchId = sc.nextInt();
                    boolean found = false;
                    for (int i = 0; i < count; i++) {
                        if (emp[i] instanceof Employee) { 
                            Employee e = (Employee) emp[i];
                            if (e.getId() == searchId) {
                                e.printDetails();
                                found = true;
                            }
                        }
                    }
                    if (!found)
                        System.out.println("ID not found.");
                    break;

                case 4:
                    System.out.print("Enter year to search: ");
                    int year = sc.nextInt();
                    found = false;
                    for (int i = 0; i < count; i++) {
                        if (emp[i] instanceof Employee e && e.getDateOfJoin().getYear() == year) {
                            e.printDetails();
                            found = true;
                        }
                    }
                    if (!found)
                        System.out.println("No employee joined in that year.");
                    break;

                case 5:
                    Employee max = (Employee) emp[0];
                    for (int i = 1; i < count; i++) {
                        if (emp[i] instanceof Employee e && e.getSalary() > max.getSalary()) {
                            max = e;
                        }
                    }
                    System.out.println("Max Salary Employee:");
                    max.printDetails();
                    break;

                case 6:
                    Employee min = (Employee) emp[0];
                    for (int i = 1; i < count; i++) {
                        if (emp[i] instanceof Employee e && e.getSalary() < min.getSalary()) {
                            min = e;
                        }
                    }
                    System.out.println("Min Salary Employee:");
                    min.printDetails();
                    break;
            }
        }
        System.out.println("Exiting Application...");
        sc.close();
    }
}
