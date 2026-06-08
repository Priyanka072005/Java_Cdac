package com.hospital.dbutil;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Dbutil{
	public final static String url = "jdbc:mysql://localhost:3306/hospital_db";
	public final static String username = "root";
	public final static String password = "manager";
	
	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(url,username,password);
	}

}
