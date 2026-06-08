package com.sunbeam.mobilestore.mainmenu;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.sunbeam.mobilestore.entity.Mobile;
import com.sunbeam.mobilestore.entity.User;
import com.sunbeam.mobilestore.gui.LoginWindow;
import com.sunbeam.mobilestore.util.DbUtil;

public class Program {

	public static void addUser(User user) {

		String sql = "INSERT INTO user(name,email,password,city) VALUES(?,?,?,?)";
		try (Connection connection = DbUtil.getConnection()) {
			try (PreparedStatement insertStatement = connection.prepareStatement(sql)) {
				insertStatement.setString(1, user.getName());
				insertStatement.setString(2, user.getEmail());
				insertStatement.setString(3, user.getPassword());
				insertStatement.setString(4, user.getCity());
				insertStatement.executeUpdate();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void addMobile(Scanner sc) {
		Mobile mobile = new Mobile();
		mobile.accept(sc);
		String sql = "INSERT INTO mobile(company,model,price) VALUES(?,?,?)";
		try (Connection connection = DbUtil.getConnection()) {
			try (PreparedStatement insertStatement = connection.prepareStatement(sql)) {
				insertStatement.setString(1, mobile.getCompany());
				insertStatement.setString(2, mobile.getModel());
				insertStatement.setDouble(3, mobile.getPrice());
				insertStatement.executeUpdate();
				System.out.println("Mobile added successfully ...");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static List<Mobile> getAllMobiles() {
		String sql = "SELECT * FROM mobile";
		try (Connection connection = DbUtil.getConnection()) {
			try (PreparedStatement selectStatement = connection.prepareStatement(sql)) {
				ResultSet rs = selectStatement.executeQuery();
				List<Mobile> mobileList = new ArrayList<>();
				while (rs.next()) {
					Mobile mobile = new Mobile();
					mobile.setMobileid(rs.getInt(1));
					mobile.setCompany(rs.getString(2));
					mobile.setModel(rs.getString(3));
					mobile.setPrice(rs.getDouble(4));
					mobileList.add(mobile);
				}
//				mobileList.forEach(m -> System.out.println(m));
				return mobileList;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	public static void placeOrder(int mobileid, int userid) {
		String sql = "INSERT INTO orders(mobileid,userid) VALUES(?,?)";
		try (Connection connection = DbUtil.getConnection()) {
			try (PreparedStatement insertStatement = connection.prepareStatement(sql)) {
				insertStatement.setInt(1, mobileid);
				insertStatement.setInt(2, userid);
				insertStatement.executeUpdate();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static List<Mobile> orderHistory(int userid) {
		String sql = "SELECT m.mobileid, m.company,m.model,m.price FROM mobile m INNER JOIN orders o ON m.mobileid=o.mobileid WHERE o.userid=?";
		try (Connection connection = DbUtil.getConnection()) {
			try (PreparedStatement selectStatement = connection.prepareStatement(sql)) {
				selectStatement.setInt(1, userid);
				ResultSet rs = selectStatement.executeQuery();
				List<Mobile> mobileList = new ArrayList<>();
				while (rs.next()) {
					Mobile mobile = new Mobile();
					mobile.setMobileid(rs.getInt(1));
					mobile.setCompany(rs.getString(2));
					mobile.setModel(rs.getString(3));
					mobile.setPrice(rs.getDouble(4));
					mobileList.add(mobile);
				}
//				mobileList.forEach(m -> System.out.println(m));
				return mobileList;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	public static User loginUser(String email, String passsword) {
		User user = new User();
		user.setEmail(email);
		user.setPassword(passsword);

		String sql = "SELECT * FROM user WHERE email = ? AND password = ?";
		try (Connection connection = DbUtil.getConnection()) {
			try (PreparedStatement selectStatement = connection.prepareStatement(sql)) {
				selectStatement.setString(1, user.getEmail());
				selectStatement.setString(2, user.getPassword());
				ResultSet rs = selectStatement.executeQuery();
				if (rs.next()) {
					user.setUserid(rs.getInt(1));
					user.setName(rs.getString(2));
					user.setCity(rs.getString(5));
					return user;
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		LoginWindow loginWindow = new LoginWindow();
		loginWindow.setSize(900, 600);
		loginWindow.setVisible(true);
	}

}
