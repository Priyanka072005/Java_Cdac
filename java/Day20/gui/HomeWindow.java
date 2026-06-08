package com.sunbeam.mobilestore.gui;

import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import com.sunbeam.mobilestore.entity.Mobile;
import com.sunbeam.mobilestore.entity.User;
import com.sunbeam.mobilestore.mainmenu.Program;

public class HomeWindow extends JFrame {
	User user;
	JLabel labelGreeting;
	JButton buttonPurchase;
	JButton buttonOrders;
	JButton buttonAddMobile;
	JButton buttonReferesh;
	JTable productTable;
	JScrollPane scrollPane;
	List<Mobile> mobilesList;

	public HomeWindow(User user) {
		this.setTitle("Home");
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.setLayout(null);
		this.user = user;

		labelGreeting = new JLabel("hello " + user.getName());
		labelGreeting.setBounds(20, 30, 150, 30);
		this.add(labelGreeting);

		buttonPurchase = new JButton("Buy");
		buttonOrders = new JButton("Orders");
		buttonAddMobile = new JButton("Add Mobile");
		buttonReferesh = new JButton("Refresh");

		buttonPurchase.setBounds(50, 70, 120, 30);
		buttonOrders.setBounds(180, 70, 120, 30);
		buttonAddMobile.setBounds(310, 70, 120, 30);
		buttonReferesh.setBounds(440, 70, 120, 30);

		this.add(buttonPurchase);
		this.add(buttonOrders);
		this.add(buttonAddMobile);
		this.add(buttonReferesh);

		Object[] colNames = { "mobileid", "company", "model", "price" };
		DefaultTableModel defaultTableModel = new DefaultTableModel(colNames, 0);

		productTable = new JTable(defaultTableModel);
		scrollPane = new JScrollPane(productTable);
		scrollPane.setBounds(50, 120, 500, 400);
		this.add(scrollPane);

		buttonReferesh.addActionListener(e -> {
			defaultTableModel.setRowCount(0);
			mobilesList = Program.getAllMobiles();
			mobilesList.forEach(m -> {
				defaultTableModel.addRow(new Object[] { m.getMobileid(), m.getCompany(), m.getModel(), m.getPrice() });
			});
		});

		buttonPurchase.addActionListener(e -> {
			int rowindex = productTable.getSelectedRow();
			int mobileid = (Integer) productTable.getValueAt(rowindex, 0);
			Program.placeOrder(mobileid, user.getUserid());
			String message = "You purchaced a " + productTable.getValueAt(rowindex, 1) + " - "
					+ productTable.getValueAt(rowindex, 2) + " for Rs - " + productTable.getValueAt(rowindex, 3);
			JOptionPane.showMessageDialog(HomeWindow.this, message);
		});

		buttonOrders.addActionListener(e -> {
			OrderHistoryDialogBox orderHistoryDialogBox = new OrderHistoryDialogBox(user.getUserid());
			orderHistoryDialogBox.setSize(900, 600);
			orderHistoryDialogBox.setModal(true);
			orderHistoryDialogBox.setVisible(true);
		});
	}

}
