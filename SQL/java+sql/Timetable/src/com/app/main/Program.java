package com.app.main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import com.app.users.Student;
import com.app.util.Dbutil;
import com.app.window.HomeWindow;
import com.app.window.LoginWindow;

public class Program {

	public static void addStudent(Student student) {
		String sql = "INSERT INTO student(name,course,year,email,password)VALUES(?,?,?,?,?)";
		try(Connection conn = Dbutil.getConnection()){
			try(PreparedStatement insert = conn.prepareStatement(sql)){
				insert.setString(1, student.getName());
				insert.setString(2, student.getCourse());
				insert.setString(3, student.getYear());
				insert.setString(4, student.getEmail());;
				insert.setString(5, student.getPassword());
				
				insert.executeUpdate();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static Student login(String email,String password) {
		Student student = new Student();
		student.setEmail(email);
        student.setPassword(password);
		String sql   = "SELECT * FROM student WHERE email = ? AND password = ?";
		try(Connection conn = Dbutil.getConnection()){
			try(PreparedStatement select = conn.prepareStatement(sql)){
				select.setString(1, email.trim());
				select.setString(2, password.trim());
				ResultSet rs = select.executeQuery();
				if(rs.next()) { 
					student.setName(rs.getString("name"));
					student.setCourse(rs.getString("course"));
					student.setYear(rs.getString("year"));
					return student;
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		HomeWindow Home = new HomeWindow();
		Home.setSize(900, 600);
		Home.setVisible(true);
	}

}
