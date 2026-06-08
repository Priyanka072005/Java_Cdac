package com.app.employee;

public class Person {
	protected String name;
	protected MyDate dateOfBirth;
	
	
	public Person(String name,MyDate dateOfBirth) {
		this.name = name;
		this.dateOfBirth = dateOfBirth;
	}
	
	public String getName() {
		return this.name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public MyDate getDateOfBirth() {
		return this.dateOfBirth;
	}
	
	public void setDateOfBirth(MyDate dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	@Override
	public String toString() {
		return "name=" + name + ", dateOfBirth=" + dateOfBirth;
	}

}
