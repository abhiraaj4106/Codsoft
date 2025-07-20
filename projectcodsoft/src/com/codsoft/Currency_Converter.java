package com.codsoft;

import javax.swing.*;
import java.awt.event.*;

public class Currency_Converter {
	
	    public Currency_Converter() {
	        JFrame frame = new JFrame("Currency Converter");

	        JLabel label = new JLabel("Amount:");
	        label.setBounds(50, 20, 100, 30);
	        JTextField amountField = new JTextField();
	        amountField.setBounds(150, 20, 100, 30);

	        String[] currencies = {"USD to INR", "EUR to INR"};
	        JComboBox<String> currencyBox = new JComboBox<>(currencies);
	        currencyBox.setBounds(50, 60, 200, 30);

	        JButton convertBtn = new JButton("Convert");
	        convertBtn.setBounds(100, 100, 100, 30);

	        convertBtn.addActionListener(e -> {
	            double amount = Double.parseDouble(amountField.getText());
	            double result = 0.0;
	            String selected = (String) currencyBox.getSelectedItem();
	            if (selected.equals("USD to INR")) {
	                result = amount * 83.2;
	            } else if (selected.equals("EUR to INR")) {
	                result = amount * 90.3;
	            }
	            JOptionPane.showMessageDialog(frame, "Converted Amount: ₹" + result);
	        });

	        frame.add(label);
	        frame.add(amountField);
	        frame.add(currencyBox);
	        frame.add(convertBtn);
	        frame.setSize(320, 200);
	        frame.setLayout(null);
	        frame.setVisible(true);
	        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    }

	    public static void main(String[] args) {
	        new Currency_Converter();
	    }
	

}
