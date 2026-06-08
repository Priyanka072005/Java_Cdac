package com.app.window;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JPasswordField;


import com.app.main.Program;
import com.app.users.Student;

public class LoginWindow extends JFrame{
	JLabel labelEmail;
	JTextField textEmail;
	JLabel labelPassword;
	JPasswordField textPassword;
	JButton login;
	
	public LoginWindow() {
		this.setTitle("Login");
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.setLayout(null);
		
		labelEmail = new JLabel("Email : ");
		textEmail = new JTextField();
		labelPassword = new JLabel("Password : ");
		textPassword = new JPasswordField();
		login = new JButton("Login");
		
		labelEmail.setBounds(50, 50, 100, 30);
		textEmail.setBounds(200, 50, 200, 30);
		labelPassword.setBounds(50, 100, 200, 30);
		textPassword.setBounds(200, 100, 200, 30);
		login.setBounds(100, 200, 150, 30);
		
		this.add(labelEmail);
		this.add(textEmail);
		this.add(labelPassword);
		this.add(textPassword);
		this.add(login);
		
		login.addActionListener(e->{
			String email = textEmail.getText().trim();
			String password = new String(textPassword.getPassword()).trim();
			Student student = Program.login( email, password);
			if(student != null) {
				JOptionPane.showMessageDialog(this, "Login Successful!");
				Option option = new Option();
				option.setSize(900, 600);
				option.setVisible(true);
				this.dispose();
				
			}else {
				JOptionPane.showMessageDialog(this, "Invalid Credientials");
			}
		});
	}
}
