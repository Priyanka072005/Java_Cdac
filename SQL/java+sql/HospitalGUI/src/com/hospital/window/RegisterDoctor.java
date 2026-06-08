package com.hospital.window;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import com.hospital.code.Doctor;
import com.hospital.main.Program;

public class RegisterDoctor extends JDialog{
	JLabel labelName;
	JLabel labelSpecification;
	JLabel labelAvailable;
	
	JTextField textName;
	JTextField textAvailable;
	JTextField textSpecification;
	JButton register;

	public RegisterDoctor(Doctor doctor) {
		this.setTitle("Doctor registration");
		this.setLayout(null);
		
		labelName = new JLabel("Name : ");
		labelAvailable = new JLabel("Available time : ");
		labelSpecification = new JLabel("Specification : ");
		
		textName = new JTextField();
		textAvailable = new JTextField();
		textSpecification = new JTextField();

		register = new JButton("Register");
		
		labelName.setBounds(50, 50, 100, 30);
		labelSpecification.setBounds(50, 100, 100, 30);
		labelAvailable.setBounds(50, 150, 100, 30);
		
		textName.setBounds(200, 50, 200, 30);
		textSpecification.setBounds(200, 100, 200, 30);
		textAvailable.setBounds(200, 150, 200, 30);
		
		register.setBounds(200, 300, 100, 40);
		
		this.add(labelAvailable);
		this.add(labelName);
		this.add(labelSpecification);
		this.add(textName);
		this.add(textSpecification);
		this.add(textAvailable);
		this.add(register);
		
		register.addActionListener(e->{
			doctor.setName(textName.getText());
			doctor.setSpecification(textSpecification.getText());
			doctor.setAvailable(textAvailable.getText());
			Program.addDoctor(doctor);
			if(doctor!=null) {
				JOptionPane.showMessageDialog(this, "Doctor added successful");
				HospitalWindow hospital = new HospitalWindow();
				hospital.setSize(900, 600);
				hospital.setVisible(true);
				this.dispose();
			}
		});


		

	}

}
