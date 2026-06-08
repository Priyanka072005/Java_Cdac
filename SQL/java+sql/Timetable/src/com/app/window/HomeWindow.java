package com.app.window;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

import com.app.users.Student;

public class HomeWindow extends JFrame{
	JLabel labelName;
	JButton login;
	JButton signIn;
	
	public HomeWindow() {
		this.setTitle("Welcome");
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.setLayout(null);
		
		labelName = new JLabel("Welcome to the college");
		login = new JButton("Login");
		signIn = new JButton("Sign In");
		
		labelName.setBounds(300, 200, 500, 50);
		login.setBounds(250, 300, 100, 40);
		signIn.setBounds(400, 300, 100, 40);
		
		this.add(labelName);
		this.add(login);
		this.add(signIn);
		
		login.addActionListener(e->{
			LoginWindow login = new LoginWindow();
			login.setSize(900, 600);
			login.setVisible(true);
			this.dispose();
		});
		
		signIn.addActionListener(e->{
			Register register = new Register();
			register.setSize(900, 600);
			register.setVisible(true);
			this.dispose();
		});
	}
}
