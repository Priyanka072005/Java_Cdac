package com.app.window;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import com.app.main.Program;
import com.app.users.Student;

public class Register extends JFrame{
	JLabel labelName;
	JTextField textName;
	JLabel labelEmail;
	JTextField textEmail;
	JLabel labelPassword;
	JTextField textPassword;
	JLabel labelCourse;
	JTextField textCourse;
	JLabel labelYear;
	JTextField textYear;
	JButton signIn;
	
	public Register() {
		this.setTitle("Register");
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.setLayout(null);
		
		labelName = new JLabel("Name : ");
		labelPassword = new JLabel("Password : ");
		labelEmail = new JLabel("Email : ");
		labelCourse = new JLabel("Course : ");
		labelYear = new JLabel("Year : ");
		
		textName = new JTextField();
		textEmail = new JTextField();
		textPassword = new JTextField();
		textCourse = new JTextField();
		textYear = new JTextField();
		
		signIn = new JButton("Sign In");
		
		labelName.setBounds(50, 50, 100, 30);
		textName.setBounds(200, 50, 200, 30);
		labelEmail.setBounds(50, 100, 100, 30);
		textEmail.setBounds(200, 100, 200, 30);
		labelPassword.setBounds(50, 150, 100, 30);
		textPassword.setBounds(200, 150, 200, 30);
		labelCourse.setBounds(50, 200, 100, 30);
		textCourse.setBounds(200, 200, 200, 30);
		labelYear.setBounds(50, 250, 100, 30);
		textYear.setBounds(200, 250, 200, 30);
		signIn.setBounds(150, 300, 100, 40);
		
		this.add(labelName);
		this.add(labelEmail);
		this.add(labelPassword);
		this.add(labelCourse);
		this.add(labelYear);
		this.add(textName);
		this.add(textEmail);
		this.add(textPassword);
		this.add(textCourse);
		this.add(textYear);
		this.add(signIn);
		
		signIn.addActionListener(e->{
			Student student = new Student();
			student.setName(textName.getText());
			student.setCourse(textCourse.getText());
			student.setYear(textYear.getText());
			student.setEmail(textEmail.getText());
			student.setPassword(textPassword.getText());
			
			Program.addStudent(student);
			
			if(student != null) {
				JOptionPane.showMessageDialog(this, "Registration succesfull");
				LoginWindow login = new LoginWindow();
				login.setSize(900, 600);
				login.setVisible(true);
				this.dispose();
			}
		});
		
	}
}
