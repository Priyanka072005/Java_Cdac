package com.mobileStore.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Dbutil {
	private static final String url = "jdbc:mysql://localhost:3306/mobile_db";
	private static final String username = "root";
	private static final String password = "manager";
	
	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(url,username,password);
	}
}
