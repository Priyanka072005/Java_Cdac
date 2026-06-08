package com.app.users;

public class Faculty {
	private int faculty_id ;
    private String name;
    private String subject;
    private String email;
    private String password ;
    
    public Faculty() {
    	
    }

	public Faculty(int faculty_id, String name, String subject, String email, String password) {
		super();
		this.faculty_id = faculty_id;
		this.name = name;
		this.subject = subject;
		this.email = email;
		this.password = password;
	}

	public int getFaculty_id() {
		return faculty_id;
	}

	public void setFaculty_id(int faculty_id) {
		this.faculty_id = faculty_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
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
		return "[faculty_id=" + faculty_id + ", name=" + name + ", subject=" + subject + ", email=" + email
				+ ", password=" + password + "]";
	}
    
}
