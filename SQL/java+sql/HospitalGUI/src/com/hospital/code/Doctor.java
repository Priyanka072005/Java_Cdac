package com.hospital.code;

import java.util.Scanner;

public class Doctor {
	private int doctorId;
	private String name;
	private String specification;
	private String available;
	
	public Doctor() {
		
	}
	
	public Doctor(int doctorId, String name, String specification, String available) {
		super();
		this.doctorId = doctorId;
		this.name = name;
		this.specification = specification;
		this.available = available;
	}

	public int getDoctorId() {
		return doctorId;
	}

	public void setDoctorId(int doctorId) {
		this.doctorId = doctorId;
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

	public String getAvailable() {
		return available;
	}

	public void setAvailable(String available) {
		this.available = available;
	}

	@Override
	public String toString() {
		return "[doctorId=" + doctorId + ", name=" + name + ", specification=" + specification + ", available="
				+ available + "]";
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
