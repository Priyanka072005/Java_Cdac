package com.sunbeam.mobilestore.gui;

import java.util.List;

import javax.swing.JDialog;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import com.sunbeam.mobilestore.entity.Mobile;
import com.sunbeam.mobilestore.mainmenu.Program;

public class OrderHistoryDialogBox extends JDialog {
	JTable productTable;
	JScrollPane scrollPane;
	List<Mobile> mobilesList;

	public OrderHistoryDialogBox(int userid) {
		this.setTitle("Order History");
		this.setLayout(null);

		Object[] colNames = { "mobileid", "company", "model", "price" };
		DefaultTableModel defaultTableModel = new DefaultTableModel(colNames, 0);
		mobilesList = Program.orderHistory(userid);
		mobilesList.forEach(m -> {
			defaultTableModel.addRow(new Object[] { m.getMobileid(), m.getCompany(), m.getModel(), m.getPrice() });
		});

		productTable = new JTable(defaultTableModel);
		scrollPane = new JScrollPane(productTable);
		scrollPane.setBounds(50, 50, 500, 400);
		this.add(scrollPane);

	}

}
