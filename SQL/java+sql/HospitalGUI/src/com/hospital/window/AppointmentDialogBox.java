package com.hospital.window;

import java.util.List;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import com.hospital.code.Patient;
import com.hospital.main.Program;

public class AppointmentDialogBox extends JDialog{
	JTable appointmentTable;
	JScrollPane scrollPane;
	JButton back;
	JButton cancelAppointment;
	
	public AppointmentDialogBox(int doctorid) {

		this.setTitle("Appointment history");
		this.setLayout(null);
		
		Object[] colNames = {"Appointmentid", "Patientid","Patient Name", "Age","Username","Gender","Contact"};
		DefaultTableModel defaultTableModel = new DefaultTableModel(colNames, 0);
		defaultTableModel.setRowCount(0);
		List<Patient> patientList;

		patientList = Program.appointmentHistory(doctorid);
		patientList.forEach(p->{
			defaultTableModel.addRow(new Object[] {p.getPatientid(),p.getName(), p.getAge(),p.getUsername(), p.getGender(),p.getContact() });
			
		});
		
		appointmentTable = new JTable(defaultTableModel);
		scrollPane = new JScrollPane(appointmentTable);
		back = new JButton("Back");
		cancelAppointment = new JButton("Cancel Appointment");
		scrollPane.setBounds(100, 50, 700, 300);
		back.setBounds(300, 450, 150, 40);
		cancelAppointment.setBounds(500, 450, 150, 40);
		this.add(scrollPane);
		this.add(back);
		this.add(cancelAppointment);
		
		back.addActionListener(e->{
			this.dispose();
			HospitalWindow hospitalWindow = new HospitalWindow();
			hospitalWindow.setSize(900, 600);
			hospitalWindow.setVisible(true);
		});
		
		cancelAppointment.addActionListener(e->{
			int row = appointmentTable.getSelectedRow();
			int appointmentid = (Integer)appointmentTable.getValueAt(row, 0);
			
			Program.cancelAppointment(appointmentid);
			JOptionPane.showMessageDialog(this, "Appointment Cancel successfully");
			
		});
		
		
		
		 
		
	}
}
