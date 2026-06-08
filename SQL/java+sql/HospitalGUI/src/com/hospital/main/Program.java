package com.hospital.main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.hospital.code.Doctor;
import com.hospital.code.Patient;
import com.hospital.dbutil.Dbutil;
import com.hospital.window.HomeWindow;


public class Program {

	public static void addPatient(Patient patient) {
		String sql = "INSERT INTO patient(name,age,gender,contact,username,password) VALUES (?,?,?,?,?,?)";
		try(Connection conn = Dbutil.getConnection()){
			try(PreparedStatement insert = conn.prepareStatement(sql)){
				insert.setString(1, patient.getName());
				insert.setInt(2, patient.getAge());
				insert.setString(3, patient.getGender());
				insert.setInt(4, patient.getContact());
				insert.setString(5, patient.getUsername());
				insert.setString(6, patient.getPassword());
				
				insert.executeUpdate();
				
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static void addDoctor(Doctor doctor) {
		String sql = "INSERT INTO doctor(name,specification,available)VALUES(?,?,?)";
		try(Connection conn = Dbutil.getConnection()){
			try(PreparedStatement insert = conn.prepareStatement(sql)){
				insert.setString(1, doctor.getName());
				insert.setString(2, doctor.getSpecification());
				insert.setString(3, doctor.getAvailable());
				insert.executeUpdate();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	
	public static Patient patientLogin(String username, String password) {
		Patient patient = new Patient();
		patient.setUsername(username);
		patient.setPassword(password);
		String sql = "SELECT * FROM patient WHERE username = ? AND password = ?";
		try(Connection conn = Dbutil.getConnection()){
			try(PreparedStatement select = conn.prepareStatement(sql)){
				select.setString(1, patient.getUsername());
				select.setString(2, patient.getPassword());
				ResultSet rs = select.executeQuery();
				while(rs.next()) {
					patient.setPatientid(rs.getInt(1));
					patient.setName(rs.getString(2));
					patient.setAge(rs.getInt(3));
					patient.setGender(rs.getString(4));
					patient.setContact(rs.getInt(5));
					return patient;
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public static List<Doctor> getAllDoctor() {
		String sql = "SELECT * FROM doctor";
		try(Connection conn = Dbutil.getConnection()){
			try(PreparedStatement select = conn.prepareStatement(sql)){
				ResultSet rs = select.executeQuery();
				List<Doctor> doctorList = new ArrayList<>();
				while(rs.next()) {
					Doctor doctor = new Doctor();
					doctor.setDoctorId(rs.getInt(1));
					doctor.setName(rs.getString(2));
					doctor.setSpecification(rs.getString(3));
					doctor.setAvailable(rs.getString(4));
					doctorList.add(doctor);
				}
				return doctorList;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	
	public static void bookAppointment(int doctorid, int patientid) {
		String sql = "INSERT INTO appointment(patientid, doctorid)VALUES(?,?)";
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
	
	public static List<Patient> appointmentHistory(int doctorid){
		String sql = "SELECT p.patientid, p.name, p.username, p.age, p.gender, p.contact " +
	             "FROM patient p INNER JOIN appointment a ON p.patientid = a.patientid " +
	             "WHERE a.doctorid = ?";
		try(Connection conn = Dbutil.getConnection()){
			try(PreparedStatement select = conn.prepareStatement(sql)){
				select.setInt(1, doctorid);
				ResultSet rs = select.executeQuery();
				List<Patient> patientList = new ArrayList<>();
				while(rs.next()) {
					Patient patient = new Patient();
					patient.setPatientid(rs.getInt(1));
					patient.setName(rs.getString(2));
					patient.setUsername(rs.getString(3));
					patient.setAge(rs.getInt(4));
					patient.setGender(rs.getString(5));
					patient.setContact(rs.getInt(6));
					patientList.add(patient);
				}
				return patientList;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public static void logout(Patient patient) {
		patient = null;
	}
	
	public static void cancelAppointment(int appointmentid) {
		String sql = "DELETE FROM appointment WHERE appointmentid = ?";
		try(Connection conn = Dbutil.getConnection()){
			try(PreparedStatement delete = conn.prepareStatement(sql)){
				delete.setInt(1, appointmentid);
				delete.executeUpdate();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		
		HomeWindow home = new HomeWindow();
		home.setSize(900,600);
		home.setVisible(true);
		
	}

}
