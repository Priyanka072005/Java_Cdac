package com.hospital.code;

import java.util.Scanner;

public class Patient {
	private int patientid;
	private String name;
	private int age;
	private String gender;
	private int contact;
	private String username;
	private String password;
	private String city;
	
	public Patient() {
		
	}

	public Patient(int patientid, String name, int age, String gender, int contact, String username, String password,String city) {
		super();
		this.patientid = patientid;
		this.name = name;
		this.age = age;
		this.gender = gender;
		this.contact = contact;
		this.username = username;
		this.password = password;
		this.city = city;
	}

	public int getPatientid() {
		return patientid;
	}

	public void setPatientid(int patientid) {
		this.patientid = patientid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public int getContact() {
		return contact;
	}

	public void setContact(int contact) {
		this.contact = contact;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public void setCity(String city) {
		this.city = city;
	}
	
	public String getCity() {
		return city;
	}
	
	@Override
	public String toString() {
		return "Patient [patientid=" + patientid + ", name=" + name + ", age=" + age + ", gender=" + gender
				+ ", contact=" + contact + ", username=" + username + ", password=" + password + "]";
	}

	public void accept(Scanner sc) {
		System.out.println("Enter the Patient name - ");
		name = sc.next();
		System.out.println("Enter the username - ");
		username = sc.next();
		System.out.println("Enter the password - ");
		password = sc.next();
		System.out.println("Enter the patient age - ");
		age = sc.nextInt();
		System.out.println("Enter the patient gender - ");
		gender = sc.next();
		System.out.println("Enter the contact number - ");
		contact = sc.nextInt();
		
		
	}

	public void setAge2(String text) {
		String age = (String)text;
	}
	
	public void setContact2(String text) {
		String contact = (String)text;
	}
}
