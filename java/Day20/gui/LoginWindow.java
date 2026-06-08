package com.sunbeam.mobilestore.gui;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import com.sunbeam.mobilestore.entity.User;
import com.sunbeam.mobilestore.mainmenu.Program;

public class LoginWindow extends JFrame {
	JLabel lableEmail;
	JLabel lablePassword;
	JTextField textEmail;
	JTextField textPassword;
	JButton buttonLogin;
	JButton buttonRegister;

	public LoginWindow() {
		this.setTitle("Login Screen");
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.setLayout(null);

		// objects of all required components
		lableEmail = new JLabel("Email : ");
		lablePassword = new JLabel("Password : ");
		textEmail = new JTextField();
		textPassword = new JTextField();
		buttonLogin = new JButton("Login");
		buttonRegister = new JButton("Register");

		// set the bounds for all the components
		lableEmail.setBounds(50, 50, 80, 30);
		textEmail.setBounds(140, 50, 200, 30);

		lablePassword.setBounds(50, 100, 80, 30);
		textPassword.setBounds(140, 100, 200, 30);

		buttonLogin.setBounds(50, 150, 100, 30);
		buttonRegister.setBounds(160, 150, 100, 30);

		// add the components in the window
		this.add(lableEmail);
		this.add(lablePassword);
		this.add(textEmail);
		this.add(textPassword);
		this.add(buttonLogin);
		this.add(buttonRegister);

		buttonLogin.addActionListener(e -> {	
			String email = textEmail.getText();
			String password = textPassword.getText();
			User user = Program.loginUser(email, password);
			if (user != null) {
				JOptionPane.showMessageDialog(LoginWindow.this, "Login Successful");
				// open a new window called as HomeWindow
				HomeWindow homeWindow = new HomeWindow(user);
				homeWindow.setSize(900, 600);
				homeWindow.setVisible(true);
				this.dispose();
			} else
				JOptionPane.showMessageDialog(LoginWindow.this, "Invalid Credentials");
		});

		buttonRegister.addActionListener(e -> {
			// Open a RegisterDialogBox
			RegisterDialogBox registerDialogBox = new RegisterDialogBox();
			registerDialogBox.setSize(900, 600);
			registerDialogBox.setModal(true);
			registerDialogBox.setVisible(true);
		});
	}

}
