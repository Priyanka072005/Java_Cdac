package com.hospital.window;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

import com.hospital.code.Patient;
import com.hospital.main.Program;

public class HomeWindow extends JFrame{
	JLabel labelName;
	JButton login;
	JButton register;

	
	
	public HomeWindow(){
			this.setTitle("Home");
			this.setDefaultCloseOperation(EXIT_ON_CLOSE);
			this.setLayout(null);
			
			labelName = new JLabel("Welcome to the Hospital Management");
			login = new JButton("Login");
			register = new JButton("Register");
			
			labelName.setBounds(350, 250, 300, 40);
			login.setBounds(300, 360, 100, 30);
			register.setBounds(500, 360, 100, 30);
			
			this.add(labelName);
			this.add(login);
			this.add(register);
			
			login.addActionListener(e->{
				PatientWindow patient = new PatientWindow();
				patient.setSize(900, 600);
				patient.setVisible(true);
				this.dispose();
			});
			
			register.addActionListener(e->{
				RegisterDialogBox register = new RegisterDialogBox();
				register.setSize(900, 600);
				register.setVisible(true);
				this.dispose();
				
			});
			
	}
}
