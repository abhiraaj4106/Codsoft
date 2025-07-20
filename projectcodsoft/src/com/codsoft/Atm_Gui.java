package com.codsoft;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class Atm_Gui {

	 private double balance = 1000.0;

	    public Atm_Gui() {
	        JFrame frame = new JFrame("ATM Interface");

	        JLabel label = new JLabel("Choose Operation:");
	        label.setBounds(50, 20, 200, 30);

	        JButton depositBtn = new JButton("Deposit");
	        depositBtn.setBounds(50, 60, 150, 30);

	        JButton withdrawBtn = new JButton("Withdraw");
	        withdrawBtn.setBounds(50, 100, 150, 30);

	        JButton checkBtn = new JButton("Check Balance");
	        checkBtn.setBounds(50, 140, 150, 30);

	        depositBtn.addActionListener(e -> {
	            String input = JOptionPane.showInputDialog("Enter amount to deposit:");
	            double amount = Double.parseDouble(input);
	            if (amount > 0) {
	                balance += amount;
	                JOptionPane.showMessageDialog(frame, "Deposited ₹" + amount);
	            } else {
	                JOptionPane.showMessageDialog(frame, "Invalid amount.");
	            }
	        });

	        withdrawBtn.addActionListener(e -> {
	            String input = JOptionPane.showInputDialog("Enter amount to withdraw:");
	            double amount = Double.parseDouble(input);
	            if (amount > 0 && amount <= balance) {
	                balance -= amount;
	                JOptionPane.showMessageDialog(frame, "Withdrawn ₹" + amount);
	            } else {
	                JOptionPane.showMessageDialog(frame, "Insufficient balance.");
	            }
	        });

	        checkBtn.addActionListener(e -> {
	            JOptionPane.showMessageDialog(frame, "Current Balance: ₹" + balance);
	        });

	        frame.add(label);
	        frame.add(depositBtn);
	        frame.add(withdrawBtn);
	        frame.add(checkBtn);
	        frame.setSize(300, 250);
	        frame.setLayout(null);
	        frame.setVisible(true);
	        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    }

	    public static void main(String[] args) {
	        new Atm_Gui();
	    }


}
