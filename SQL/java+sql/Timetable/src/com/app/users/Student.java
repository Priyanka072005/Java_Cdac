package com.app.users;

public class Student {
	private int student_id ;
	private String name;
	private String course ;
	private String year;
	private String email;
	private String password;
	
	public Student() {
		
	}

	public Student(int student_id, String name, String course, String year, String email, String password) {
		super();
		this.student_id = student_id;
		this.name = name;
		this.course = course;
		this.year = year;
		this.email = email;
		this.password = password;
	}

	public int getStudent_id() {
		return student_id;
	}

	public void setStudent_id(int student_id) {
		this.student_id = student_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public String toString() {
		return "[student_id=" + student_id + ", name=" + name + ", course=" + course + ", year=" + year
				+ ", email=" + email + ", password=" + password + "]";
	}
	
	
}
