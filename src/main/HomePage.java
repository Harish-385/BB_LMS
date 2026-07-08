package main;

import admin.AdminLogin;
import student.StudentLogin;

import javax.swing.*;
import java.awt.*;

public class HomePage extends JFrame {

    public HomePage() {

        setTitle("Learning Management System");
        setSize(600, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel title = new JLabel("LEARNING MANAGEMENT SYSTEM", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBounds(50, 40, 500, 40);
        add(title);

        JLabel subTitle = new JLabel("Welcome to LMS", SwingConstants.CENTER);
        subTitle.setFont(new Font("Arial", Font.PLAIN, 16));
        subTitle.setBounds(100, 90, 400, 30);
        add(subTitle);

        JButton btnAdmin = new JButton("Admin Login");
        btnAdmin.setBounds(180, 160, 220, 45);
        add(btnAdmin);

        JButton btnStudent = new JButton("Student Login");
        btnStudent.setBounds(180, 225, 220, 45);
        add(btnStudent);

        JButton btnExit = new JButton("Exit");
        btnExit.setBounds(180, 290, 220, 45);
        add(btnExit);

        btnAdmin.addActionListener(e -> {
            dispose();
            new AdminLogin();
        });

        btnStudent.addActionListener(e -> {
            dispose();
            new StudentLogin();
        });

        btnExit.addActionListener(e -> System.exit(0));

        setVisible(true);
    }
}