package com.hospital;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Program {
	
	public static void regPatient(Scanner sc) {
		Patient patient = new Patient();
		patient.accept(sc);
		String sql = "INSERT INTO patient(name,age,gender,contact,username,password)VALUES(?,?,?,?,?,?)";
		try(Connection conn = Dbutil.getConnection()){
			try(PreparedStatement insert = conn.prepareStatement(sql)){
				insert.setString(1, patient.getName());
				insert.setInt(2, patient.getAge());
				insert.setString(3, patient.getGender());
				insert.setInt(4, patient.getContact());
				insert.setString(5, patient.getUsername());
				insert.setString(6,patient.getPassword());
				
				insert.executeUpdate();
				
				System.out.println("Patient registered successfully:");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static void addDoctor(Scanner sc) {
		Doctors doctor = new Doctors();
		doctor.accept(sc);
		String sql = "INSERT INTO doctor(name,specification,available)VALUES(?,?,?)";
		try(Connection conn = Dbutil.getConnection()){
			try(PreparedStatement insert = conn.prepareStatement(sql)){
				insert.setString(1, doctor.getName());
				insert.setString(2, doctor.getSpecification());
				insert.setString(3, doctor.getAvailabilty());
				insert.executeUpdate();
				System.out.println("Doctors registered successfully:");

			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static void displayAllDoctors() {
		String sql = "SELECT name,specification,available FROM doctors";
		try(Connection conn = Dbutil.getConnection()){
			try(PreparedStatement select = conn.prepareStatement(sql)){
		
				ResultSet rs = select.executeQuery();
				List<Doctors> doctorList = new ArrayList<>();
				while(rs.next()) {
					Doctors doctor = new Doctors();
					doctor.setName(rs.getString(1));
					doctor.setSpecification(rs.getString(2));
					doctor.setAvailable_time(rs.getString(3));
					doctorList.add(doctor);
				}
				doctorList.forEach(d -> System.out.println(d));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	private static Patient patientLogin(Scanner sc) {
		Patient patient = new Patient();
		
		String sql = "SELECT * FROM patient WHERE username = ? AND password = ?";
		System.out.print("Enter the username - ");
		String username = sc.next();
		System.out.print("Enter the password - ");
		String password = sc.next();
		
		try(Connection conn = Dbutil.getConnection()){
			try(PreparedStatement select = conn.prepareStatement(sql)){
				select.setString(1, username);
				select.setString(2, password);
				ResultSet rs = select.executeQuery();
				if (rs.next()){
		            patient.setPatientid(rs.getInt("patientid"));
		            patient.setName(rs.getString("name"));
		            patient.setAge(rs.getInt("age"));
		            patient.setGender(rs.getString("gender"));
		            patient.setContact(rs.getInt("contact"));
		            patient.setUsername(rs.getString("username"));
		            patient.setPassword(rs.getString("password"));
		            return patient;
		        } else {
		            System.out.println("Invalid credentials. Please try again!");
		        }
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
		
	}
	
	private static void bookAppointment(Scanner sc,int patientid) {
		displayAllDoctors();
	
		System.out.println("Enter the doctor id for appointment - ");
		int doctorid = sc.nextInt();
		
		String sql = "INSERT INTO appointment(patientid,doctorid)VALUES(?,?)";
		try(Connection conn = Dbutil.getConnection()){
			try(PreparedStatement insert = conn.prepareStatement(sql)){
				insert.setInt(1, patientid);
				insert.setInt(2, doctorid);
				insert.executeUpdate();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
				
	}
	
	private static void viewAppointments(int doctorid) {
		String sql = "SELECT p.name,p.age,p.gender,p.contact,p.username FROM patient p INNER JOIN appointment o ON p.patientid = o.appointmentid WHERE o.doctorid = ?";
		try(Connection conn = Dbutil.getConnection()){
			try(PreparedStatement select = conn.prepareStatement(sql)){
				select.setInt(1, doctorid);
				ResultSet rs = select.executeQuery();
				while(rs.next()) {
					System.out.println(rs.getString(1)+"-");
					System.out.println(rs.getInt(2)+"-");
					System.out.println(rs.getString(3)+"-");
					System.out.println(rs.getInt(4)+"-");
					System.out.println(rs.getString(5)+"-");
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	private static void cancelAppointment(int patientid,Scanner sc) {
		String sql = "SELECT a.appoinmentid,d.name,d.specification FROM appointment a INNER JOIN doctor d ON a.doctorid = d.doctorid WHERE patientid = ?";
		try(Connection conn = Dbutil.getConnection()){
			try(PreparedStatement select = conn.prepareStatement(sql)){
				select.setInt(1, patientid);
				ResultSet rs = select.executeQuery();
		        List<Integer> appointmentIds = new ArrayList<>();

				while(rs.next()) {
					int appId = rs.getInt("id");
		            String docName = rs.getString("name");
		            String spec = rs.getString("specification");
		            System.out.println("Appointment ID: " + appId + " | Doctor: " + docName + " (" + spec + ")");
		            appointmentIds.add(appId);
				}
				
				if (appointmentIds.isEmpty()) {
		            System.out.println("No appointments found to cancel.");
		            return;
		        }
				System.out.println("Enter appointmentid to cancel - ");
				int cancelid = sc.nextInt();
				
				if(!appointmentIds.contains(cancelid)) {
					System.out.println("Invalid Appointment id");
					return;
				}
			
				sql = "DELETE FROM appointment WHERE appointmentid = ?";
			
				try(PreparedStatement delete = conn.prepareStatement(sql)){
					delete.setInt(1, cancelid);
					delete.executeUpdate();
					System.out.println("Appointment cancelled...");
				}
			} 
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
	}
	
	public static int menu(Scanner sc) {
		System.out.println("0.Exit");
		System.out.println("1.Register patient");
		System.out.println("2.Add doctor");
		System.out.println("3.Display All Doctors");
		System.out.println("4.Patient login");
		System.out.println("5.Book Appointment");
		System.out.println("6.View Appointment History");
		System.out.println("7.Cancel Appointment");
		System.out.println("8.logout");
		System.out.println("Enter your choice:");
		int choice = sc.nextInt();
		return choice;
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Patient patient = null;
		Doctors doctor = new Doctors();
		int choice;
		while((choice = menu(sc)) != 0) {
			switch(choice) {
			case 1 : regPatient(sc);
				break;
				
			case 2 : addDoctor(sc);
				break;
				
			case 3 : displayAllDoctors();
				break;
				
			case 4 :patient = patientLogin(sc);
					if(patient != null) {
						System.out.println("Login succesful......");
					}else {
						System.out.println("Invalid Credientials. Please try again!");
					}
				break;
					
			case 5 :if(patient != null) {
						bookAppointment(sc,patient.getPatientid());
					}else {
						System.out.println("You need to login.......");
					}
				break;
				
			case 6 :if(patient != null) {
						viewAppointments(doctor.getDoctorid());
					}else {
						System.out.println("You need to login.......");
					}
			break;
			
			case 7 :if(patient!=null) {
						cancelAppointment(patient.getPatientid(),sc);
					}else {
						System.out.println("You need to login");
					}
			
			case 8 :patient = null;
					System.out.println("Logout");
				
			default : System.out.println("Invalid choice");
			}
		}
	}
}
