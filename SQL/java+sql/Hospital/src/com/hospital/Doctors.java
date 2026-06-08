package com.hospital;

import java.util.Scanner;

public class Doctors {
	private int doctorid;
	private String name;
	private String specification;
	private String available;
	
	public Doctors() {
		
	}

	
	
	public Doctors(int doctorid, String name, String specification, String available) {
		super();
		this.doctorid = doctorid;
		this.name = name;
		this.specification = specification;
		this.available = available;
	}



	public int getDoctorid() {
		return doctorid;
	}

	public void setDoctorid(int doctorid) {
		this.doctorid = doctorid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSpecification() {
		return specification;
	}

	public void setSpecification(String specification) {
		this.specification = specification;
	}

	public String getAvailabilty() {
		return available;
	}

	public void setAvailable_time(String available) {
		this.available = available;
	}

	@Override
	public String toString() {
		return "Doctors [doctorid=" + doctorid + ", name=" + name + ", specification=" + specification
				+ ", availablility=" + available + "]";
	}



	public void accept(Scanner sc) {
		System.out.print("Enter the Doctor name - ");
		name = sc.next();
		sc.nextLine();
		System.out.print("Enter the doctors Specification - ");
		specification = sc.next();
		
		System.out.print("Enter the available time - ");
		available = sc.next();
		System.out.println();
		
	}
	
	
}
