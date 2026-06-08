package com.hospital.window;

import java.sql.Connection;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import com.hospital.code.Doctor;
import com.hospital.code.Patient;
import com.hospital.dbutil.Dbutil;
import com.hospital.main.Program;

public class HospitalWindow extends JFrame{
	
	
	JButton logout;
	JButton addDoctor;
	JButton bookAppointment;
	JButton appointmentHistory;
	
	JTable table;
	JScrollPane scrollPane;
	List<Doctor> doctorList;

	public HospitalWindow() {
		this.setTitle("Hospital");
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.setLayout(null);
	
		
		logout = new JButton("Logout");
		addDoctor = new JButton("Add Doctor");
	
		bookAppointment = new JButton("Book Appointment");
		appointmentHistory = new JButton("Appointment History");
//		cancelAppointment = new JButton("Cancel Appointment");
		
		addDoctor.setBounds(50, 50, 150, 30);
//		allDoctors.setBounds(210, 50, 150, 30);
		bookAppointment.setBounds(210, 50, 150, 30);
		appointmentHistory.setBounds(370, 50, 150, 30);
//		cancelAppointment.setBounds(210, 100, 150, 30);
		logout.setBounds(700, 30, 100, 30);
		
		this.add(logout);
		this.add(addDoctor);
//		this.add(allDoctors);
		this.add(bookAppointment);
		this.add(appointmentHistory);
//		this.add(cancelAppointment);
		
		addDoctor.addActionListener(e ->{
			Doctor doctor = new Doctor();
			RegisterDoctor rdoctor = new RegisterDoctor(doctor);
			rdoctor.setSize(900, 600);
			rdoctor.setVisible(true);
		});
		
		Object[] colNames = {"Doctorid","Name","Specification","Available"};
		
		DefaultTableModel defaultTableModel = new DefaultTableModel(colNames, 0);
		
		defaultTableModel.setRowCount(0);
		doctorList = Program.getAllDoctor();
		doctorList.forEach(d->{
			defaultTableModel.addRow(new Object[] {d.getDoctorId(), d.getName(), d.getSpecification(), d.getAvailable()});
		});
		
		
		table = new JTable(defaultTableModel);
		scrollPane = new JScrollPane(table);
		scrollPane.setBounds(50, 150, 700, 300);
		this.add(scrollPane);
		
		bookAppointment.addActionListener(e->{
			Patient patient = new Patient();
			int rowIndex = table.getSelectedRow();
			int doctorid = (Integer)table.getValueAt(rowIndex, 0);
	
			Program.bookAppointment(doctorid, patient.getPatientid());
				
			JOptionPane.showMessageDialog(HospitalWindow.this, "Appointment is booked");
			
		});
		
		appointmentHistory.addActionListener(e->{
		    int rowIndex = table.getSelectedRow();
		    if (rowIndex == -1) {
		        JOptionPane.showMessageDialog(this, "Please select a doctor first.");
		        return;
		    }
		    int doctorId = (Integer) table.getValueAt(rowIndex, 0);

			AppointmentDialogBox appointment = new AppointmentDialogBox(doctorId);
			appointment.setSize(900, 600);
			appointment.setVisible(true);
			this.dispose();
		});
		
		logout.addActionListener(e->{
			Patient patient = new Patient();
			Program.logout(patient);
			JOptionPane.showMessageDialog(this, "You want to logout.");
			HomeWindow home = new HomeWindow();
			home.setSize(900, 600);
			home.setVisible(true);
			this.dispose();
			
		});
		
		
		
	}
}
