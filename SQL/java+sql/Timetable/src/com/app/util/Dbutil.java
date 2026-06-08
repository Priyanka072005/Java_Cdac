package com.app.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Dbutil{
	private final static String url = "jdbc:mysql://localhost:3306/timetable_db";
	private final static String username = "root";
	private final static String password = "manager";
	
	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(url,username,password);
	}
}
