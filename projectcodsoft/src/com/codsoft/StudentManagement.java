package com.codsoft;

import javax.swing.*;
import java.awt.event.*;
import java.util.*;

class Student {
    int id;
    String name;
    String grade;
    public Student(int id, String name, String grade) {
        this.id = id; this.name = name; this.grade = grade;
    }
    public String toString() {
        return id + "  " + name + "  " + grade;
    }
}

public class StudentManagement {
	
	    Map<Integer, Student> students = new HashMap<>();

	    public StudentManagement() {
	        JFrame frame = new JFrame("Student Management");

	        JButton addBtn = new JButton("Add Student");
	        JButton searchBtn = new JButton("Search Student");
	        JButton removeBtn = new JButton("Remove Student");
	        JButton showAllBtn = new JButton("Display All");

	        addBtn.setBounds(50, 30, 180, 30);
	        searchBtn.setBounds(50, 70, 180, 30);
	        removeBtn.setBounds(50, 110, 180, 30);
	        showAllBtn.setBounds(50, 150, 180, 30);

	        addBtn.addActionListener(e -> {
	            int id = Integer.parseInt(JOptionPane.showInputDialog("Enter ID:"));
	            String name = JOptionPane.showInputDialog("Enter Name:");
	            String grade = JOptionPane.showInputDialog("Enter Grade:");
	            students.put(id, new Student(id, name, grade));
	            JOptionPane.showMessageDialog(frame, "Student Added.");
	        });

	        searchBtn.addActionListener(e -> {
	            int id = Integer.parseInt(JOptionPane.showInputDialog("Enter ID to search:"));
	            Student s = students.get(id);
	            if (s != null) {
	                JOptionPane.showMessageDialog(frame, s.toString());
	            } else {
	                JOptionPane.showMessageDialog(frame, "Student not found.");
	            }
	        });

	        removeBtn.addActionListener(e -> {
	            int id = Integer.parseInt(JOptionPane.showInputDialog("Enter ID to remove:"));
	            if (students.remove(id) != null) {
	                JOptionPane.showMessageDialog(frame, "Student Removed.");
	            } else {
	                JOptionPane.showMessageDialog(frame, "Student not found.");
	            }
	        });

	        showAllBtn.addActionListener(e -> {
	            StringBuilder sb = new StringBuilder();
	            for (Student s : students.values()) {
	                sb.append(s.toString()).append("\n");
	            }
	            JOptionPane.showMessageDialog(frame, sb.length() > 0 ? sb.toString() : "No students found.");
	        });

	        frame.add(addBtn);
	        frame.add(searchBtn);
	        frame.add(removeBtn);
	        frame.add(showAllBtn);
	        frame.setSize(300, 270);
	        frame.setLayout(null);
	        frame.setVisible(true);
	        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    }

	    public static void main(String[] args) {
	        new StudentManagement();
	    }
	

}
