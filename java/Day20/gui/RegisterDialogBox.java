package com.sunbeam.mobilestore.gui;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import com.sunbeam.mobilestore.entity.User;
import com.sunbeam.mobilestore.mainmenu.Program;

public class RegisterDialogBox extends JDialog {
	JLabel lableEmail;
	JLabel lablePassword;
	JLabel lableName;
	JLabel lableCity;

	JTextField textEmail;
	JTextField textPassword;
	JTextField textName;
	JTextField textCity;

	JButton buttonRegister;

	public RegisterDialogBox() {
		this.setTitle("Register");
		this.setLayout(null);

		// objects of all required components
		lableName = new JLabel("Name : ");
		lableEmail = new JLabel("Email : ");
		lablePassword = new JLabel("Password : ");
		lableCity = new JLabel("City : ");

		textName = new JTextField();
		textEmail = new JTextField();
		textPassword = new JTextField();
		textCity = new JTextField();

		buttonRegister = new JButton("Register");

		// set the bounds for all the components
		lableName.setBounds(50, 50, 80, 30);
		textName.setBounds(140, 50, 200, 30);

		lableEmail.setBounds(50, 100, 80, 30);
		textEmail.setBounds(140, 100, 200, 30);

		lablePassword.setBounds(50, 150, 80, 30);
		textPassword.setBounds(140, 150, 200, 30);

		lableCity.setBounds(50, 200, 80, 30);
		textCity.setBounds(140, 200, 200, 30);

		buttonRegister.setBounds(200, 250, 100, 30);

		// add the components in the window
		this.add(lableName);
		this.add(lableEmail);
		this.add(lablePassword);
		this.add(lableCity);

		this.add(textName);
		this.add(textEmail);
		this.add(textPassword);
		this.add(textCity);

		this.add(buttonRegister);

		buttonRegister.addActionListener(e -> {
			User user = new User();
			user.setName(textName.getText());
			user.setEmail(textEmail.getText());
			user.setPassword(textPassword.getText());
			user.setCity(textCity.getText());
			Program.addUser(user);
			JOptionPane.showMessageDialog(RegisterDialogBox.this, "Registration Successful...");
			this.dispose();
		});
	}

}
