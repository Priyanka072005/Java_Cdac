package com.hospital.window;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import com.hospital.code.Patient;
import com.hospital.main.Program;

public class RegisterDialogBox extends JDialog{
	JLabel labelName;
	JLabel labelAge;
	JLabel labelEmail;
	JLabel labelPass;
//	JLabel labelCity;
	JLabel labelGender;
	JLabel labelContact;
	
	JTextField textName;
	JTextField textAge;
	JTextField textEmail;
	JTextField textPass;
//	JTextField textCity;
	JTextField textGender;
	JTextField textContact;
	
	JButton register;
	
	public RegisterDialogBox() {
		this.setTitle("Register Patient");
		this.setLayout(null);
		
		labelName = new JLabel("Name : ");
		labelAge = new JLabel("Age : ");
		labelEmail = new JLabel("Email : ");
		labelPass = new JLabel("Password : ");
//		labelCity = new JLabel("City : ");
		labelGender = new JLabel("Gender : ");
		labelContact = new JLabel("Contact : ");

		
		textName = new JTextField();
		textAge= new JTextField();
		textEmail = new JTextField();
		textPass = new JTextField();
//		textCity = new JTextField();
		textGender = new JTextField();
		textContact = new JTextField();
		
		register = new JButton("Sign In");
		
		labelName.setBounds(50, 50, 100, 30);
		labelAge.setBounds(50, 100, 100, 30);
		labelEmail.setBounds(50, 150, 100, 30);
		labelPass.setBounds(400, 50, 100, 30);
//		labelCity.setBounds(400, 50, 100, 30);
		labelGender.setBounds(400, 100, 100, 30);
		labelContact.setBounds(400, 150, 100, 30);
		
		textName.setBounds(170, 50, 200,30);
		textAge.setBounds(170, 100, 200,30);
		textEmail.setBounds(170, 150, 200,30);
		textPass.setBounds(520, 50, 200,30);
//		textCity.setBounds(520, 50, 200,30);
		textGender.setBounds(520, 100, 200,30);
		textContact.setBounds(520, 150, 200,30);
		
		register.setBounds(350, 300, 200, 30);
		
		this.add(labelName);
		this.add(labelAge);
//		this.add(labelCity);
		this.add(labelEmail);
		this.add(labelPass);
		this.add(labelGender);
		this.add(labelContact);
		
		this.add(textName);
		this.add(textAge);
//		this.add(textCity);
		this.add(textEmail);
		this.add(textPass);
		this.add(textGender);
		this.add(textContact);
		
		this.add(register);
		
		register.addActionListener(e->{
			Patient patient = new Patient();
			patient.setName(textName.getText());
			patient.setAge2(textAge.getText());
			patient.setUsername(textEmail.getText());
			patient.setPassword(textPass.getText());
//			patient.setCity(textCity.getText());
			patient.setGender(textGender.getText());
			patient.setContact2(textName.getText());

			Program.addPatient(patient);         
			if(patient != null) {
				JOptionPane.showMessageDialog(RegisterDialogBox.this, "Patient registered successfully");

				HospitalWindow hospital = new HospitalWindow();
				hospital.setSize(900, 600);
				hospital.setVisible(true);
				this.dispose();
			}
		});

		



	}
	
}
