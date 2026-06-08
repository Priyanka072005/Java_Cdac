package com.hospital;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Dbutil {
	public static final String url = "jdbc:mysql://localhost:3306/hospital_db";
	public static final String username = "root";
	public static final String password = "manager";
	
	public static Connection getConnection() throws SQLException{
		return DriverManager.getConnection(url,username,password);
	}
}
