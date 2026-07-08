package admin;

import dao.AdminDAO;

import javax.swing.*;
import java.awt.*;

public class AdminLogin extends JFrame {

    JTextField txtUsername;
    JPasswordField txtPassword;

    JButton btnLogin;
    JButton btnClear;
    JButton btnBack;

    public AdminLogin(){

        setTitle("Admin Login");

        setSize(400,300);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new GridLayout(5,2,10,10));

        add(new JLabel("Username"));

        txtUsername = new JTextField();

        add(txtUsername);

        add(new JLabel("Password"));

        txtPassword = new JPasswordField();

        add(txtPassword);

        btnLogin = new JButton("Login");
        btnClear = new JButton("Clear");
        btnBack = new JButton("Back");

        add(btnLogin);
        add(btnClear);
        add(btnBack);

// Empty label to keep GridLayout balanced
        add(new JLabel());

        btnLogin.addActionListener(e->login());

        btnClear.addActionListener(e->{

            txtUsername.setText("");

            txtPassword.setText("");

        });
        btnBack.addActionListener(e -> {

            dispose();

            new main.HomePage();

        });

        setVisible(true);

    }

    private void login(){

        String username = txtUsername.getText();

        String password = String.valueOf(txtPassword.getPassword());

        if(username.isEmpty() || password.isEmpty()){

            JOptionPane.showMessageDialog(this,"Fill all fields");

            return;

        }

        AdminDAO dao = new AdminDAO();

        if(dao.login(username,password)){

            JOptionPane.showMessageDialog(this,"Login Successful");

            new AdminDashboard();

            dispose();


        }

        else{

            JOptionPane.showMessageDialog(this,"Invalid Username or Password");

        }

    }

}