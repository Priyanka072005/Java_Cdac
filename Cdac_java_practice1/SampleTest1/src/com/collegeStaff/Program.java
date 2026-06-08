package com.collegeStaff;
import java.util.Scanner;

public class Program {
	
	public static int menuList(Scanner sc) {
		System.out.println("1.Add Teaching Staff");
		System.out.println("2.Add Lab Staff");
		System.out.println("3.Display All Teaching Staff");
		System.out.println("4.Display All Lab Staff");
		System.out.println("5.Find Specific Teaching Staff");
		System.out.println("6.Find Specific Lab Staff");
		System.out.println("7.Display Teaching Staff who worked for highest hours");
		System.out.println("8.Display Lab Staff who have lowest salary");
		
		return sc.nextInt();

	}

	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array:");
		Staff[] stf = new Staff[sc.nextInt()];
		
		int counter = 0;
		int choice;
		while((choice = menuList(sc)) != 9) {
		try {
			switch(choice) {
					 
			case 1 : 
						 System.out.println("\nEnter Details of Teaching Staff ->");
						 System.out.println("Enter name:");
						 String name = sc.next();
						 sc.nextLine();
						 
						 System.out.println("Enter Id:");
						 int id  = sc.nextInt();
						 
						 System.out.println("noOfHours:");
						 int hours = sc.nextInt();
						 
						 System.out.println("Enter charges per Hour:");
						 double charges = sc.nextDouble();
						 
						 stf[counter++] = new TeachingStaff(id, name, hours, charges);
					 
			break;
			
			case 2 :	 System.out.println("Enter Details of lab Staff ->");
						 System.out.println("Enter name:");
						 name = sc.next();
						 sc.nextLine();
						 
						 System.out.println("Enter Id:");
						 id  = sc.nextInt();
						 
						 System.out.println("Enter Salary:");
						 double salary = sc.nextDouble();
						 
						 stf[counter++] = new LabStaff(id, name, salary);
					 
			break;
			
			case 3 : for(int i=0; i<counter; i++){
				
						if(stf != null) {
							if(stf[i] instanceof TeachingStaff) {
								System.out.println("Teaching Staff "+(i+1)+"->");
								TeachingStaff t = (TeachingStaff)stf[i];
								System.out.println(t.toString());
							}
					}
				}
			break;
			
			case 4 : for(int i=0; i<counter; i++){
						
						if(stf != null) {
							if(stf[i] instanceof LabStaff) {
								System.out.println("Lab Staff "+(i+1)+"->");
								LabStaff l = (LabStaff)stf[i];
								System.out.println(l.toString());
							}
						}
			}
			break;
			
			case 5 : System.out.println("Enter id of Teaching Staff: ");
					 int index = sc.nextInt();
					 boolean found = false;
					 
					 for(int i=0;i<counter;i++) {
						 if(stf[i] instanceof TeachingStaff) {
							 TeachingStaff t1 = (TeachingStaff)stf[i];
							 if(index == stf[i].getId()) 
								 System.out.println(t1.toString());
								 found = true;
							 }
						 }
					 
					 if(!found) {
						 System.out.println("Invalid id");
					 }
					 break;
					 
			case 6 : System.out.println("Enter id of Lab staff: ");
					 index = sc.nextInt();
					 found = false;
					 
					 for(int i=0;i<counter;i++) {
						 if(stf[i] instanceof LabStaff) {
							 LabStaff t2 = (LabStaff)stf[i];
							 if(index == stf[i].getId()) {
								 System.out.println(t2.toString());;
								 found = true;
							 }
						 }
					 }
					 if(!found) {
						 System.out.println("Invalid id");
					 }
					 break;
					 
			case 7 : System.out.print("Teaching staff who worked for highest hours : ");
					TeachingStaff max = (TeachingStaff) stf[0]; 
					for(int i=1;i<counter;i++) {
						 if(stf[i] instanceof TeachingStaff) {
							 TeachingStaff teach= (TeachingStaff) stf[i];
							 if( teach.getNoOfHours() > max.getNoOfHours()) {
								 max = teach;
							 }
						 }
					 }
					System.out.println(max.toString());
					break;
					
			case 8 : System.out.print("Labstaff who worked for lowest salary : ");
					 LabStaff min = (LabStaff) stf[0];
					 for(int i=1;i<counter;i++) {
						 if(stf[i] instanceof LabStaff) {
							 LabStaff lab = (LabStaff) stf[i];
							 if(lab.getSalary() < min.getSalary()) {
								 min = lab;
							 }
						 }
					 }
					 System.out.println(min.toString());
					 break;
					 
			case 9 : System.out.println("Exiting");
				 	 return;
			default : System.out.println("Invalid input!");
					 break;
			}
		
		}catch(Exception e) {
				System.out.println("Error : "+ e.getMessage());
			}
	}	
	}

		
		
		
	}

