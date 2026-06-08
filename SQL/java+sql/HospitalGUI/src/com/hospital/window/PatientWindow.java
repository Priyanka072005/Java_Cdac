package com.hospital.window;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import com.hospital.code.Patient;
import com.hospital.main.Program;

public class PatientWindow extends JFrame{
		JLabel labelemail;
		JTextField textemail;
		JLabel labelPassword;
		JTextField textPassword;
		
		JButton login;
		
		public PatientWindow() {
			this.setTitle("Login");
			this.setDefaultCloseOperation(EXIT_ON_CLOSE);
			this.setLayout(null);
			
			labelemail = new JLabel("Email : ");
			textemail = new JTextField();
			labelPassword = new JLabel("Password : ");
			textPassword = new JTextField();
			login = new JButton("Login");
			
			labelemail.setBounds(50, 50, 100, 30);
			textemail.setBounds(170, 50, 200, 30);
			labelPassword.setBounds(50, 100, 100, 30);
			textPassword.setBounds(170, 100, 200, 30);
			login.setBounds(100, 150, 100, 30);
			
			this.add(labelemail);
			this.add(textemail);
			this.add(labelPassword);
			this.add(textPassword);
			this.add(login);
			
			login.addActionListener(e->{
				String email = textemail.getText();
				String password = textPassword.getText();
				Patient patient = Program.patientLogin(email, password);
				if(patient != null) {
					JOptionPane.showMessageDialog(PatientWindow.this,"Login Successful");
					
					HospitalWindow hospital = new HospitalWindow();
					hospital.setSize(900, 600);
					hospital.setVisible(true);
					
				}else {
					JOptionPane.showMessageDialog(PatientWindow.this, "Invalid Credientials");
				}
				this.dispose();
			});
			
		}
		
}
