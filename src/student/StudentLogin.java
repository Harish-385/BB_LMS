package student;

import dao.StudentDAO;

import javax.swing.*;

public class StudentLogin extends JFrame {

    private JTextField txtEmail;
    private JPasswordField txtPassword;

    public StudentLogin() {

        setTitle("Student Login");
        setSize(420,300);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel l1=new JLabel("Email");
        l1.setBounds(40,40,80,30);
        add(l1);

        txtEmail=new JTextField();
        txtEmail.setBounds(140,40,200,30);
        add(txtEmail);

        JLabel l2=new JLabel("Password");
        l2.setBounds(40,90,80,30);
        add(l2);

        txtPassword=new JPasswordField();
        txtPassword.setBounds(140,90,200,30);
        add(txtPassword);

        JButton btnLogin=new JButton("Login");
        btnLogin.setBounds(40,170,90,35);
        add(btnLogin);

        JButton btnRegister=new JButton("Register");
        btnRegister.setBounds(150,170,100,35);
        add(btnRegister);

        JButton btnBack=new JButton("Back");
        btnBack.setBounds(270,170,90,35);
        add(btnBack);

        btnLogin.addActionListener(e->login());
        btnRegister.addActionListener(e->{
            dispose();
            new StudentRegister();
        });
        btnBack.addActionListener(e->{
            dispose();
            new main.HomePage();
        });
        setVisible(true);
    }

    private void login(){
        String email=txtEmail.getText().trim();
        String password=String.valueOf(txtPassword.getPassword());

        if(email.isEmpty()||password.isEmpty()){
            JOptionPane.showMessageDialog(this,"Enter Email and Password");
            return;
        }

        StudentDAO dao=new StudentDAO();

        if(dao.loginStudent(email,password)){
            JOptionPane.showMessageDialog(this,"Login Successful");
            dispose();
            new StudentDashboard(email);
        }else{
            JOptionPane.showMessageDialog(this,"Invalid Email or Password");
        }
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(StudentLogin::new);
    }
}
