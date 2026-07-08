package student;

import dao.StudentDAO;
import model.Student;

import javax.swing.*;

public class StudentRegister extends JFrame {

    private JTextField txtName, txtEmail, txtPhone, txtGender, txtDob;
    private JPasswordField txtPassword;
    private JTextArea txtAddress;

    public StudentRegister() {

        setTitle("Student Registration");
        setSize(500,600);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        addLabel("Name",30,30);
        txtName=textField(150,30);

        addLabel("Email",30,80);
        txtEmail=textField(150,80);

        addLabel("Password",30,130);
        txtPassword=new JPasswordField();
        txtPassword.setBounds(150,130,250,30);
        add(txtPassword);

        addLabel("Phone",30,180);
        txtPhone=textField(150,180);

        addLabel("Gender",30,230);
        txtGender=textField(150,230);

        addLabel("DOB (YYYY-MM-DD)",30,280);
        txtDob=textField(150,280);

        addLabel("Address",30,330);
        txtAddress=new JTextArea();
        JScrollPane sp=new JScrollPane(txtAddress);
        sp.setBounds(150,330,250,80);
        add(sp);

        JButton btnRegister=new JButton("Register");
        btnRegister.setBounds(60,450,120,35);
        add(btnRegister);

        JButton btnClear=new JButton("Clear");
        btnClear.setBounds(190,450,120,35);
        add(btnClear);

        JButton btnLogin=new JButton("Login");
        btnLogin.setBounds(320,450,120,35);
        add(btnLogin);

        btnRegister.addActionListener(e->registerStudent());
        btnClear.addActionListener(e->clearFields());
        btnLogin.addActionListener(e->{
            dispose();
            new StudentLogin();
        });

        setVisible(true);
    }

    private void registerStudent(){

        String name = txtName.getText().trim();
        String email = txtEmail.getText().trim();
        String password = String.valueOf(txtPassword.getPassword());

        if(name.isEmpty() || email.isEmpty() || password.isEmpty()){
            JOptionPane.showMessageDialog(this,"Please fill all required fields.");
            return;
        }

        try {
            Student s=new Student();
            s.setStudentName(name);
            s.setEmail(email);
            s.setPassword(password);
            s.setPhone(txtPhone.getText());
            s.setGender(txtGender.getText());
            s.setDob(txtDob.getText());
            s.setAddress(txtAddress.getText());

            StudentDAO dao=new StudentDAO();

            if(dao.addStudent(s)){
                JOptionPane.showMessageDialog(this,"Registration Successful! Please Login");
                clearFields();
                dispose();
                new StudentLogin();
            }else{
                JOptionPane.showMessageDialog(this,"Registration Failed - Email already exists or database error");
            }
        } catch(Exception e) {
            JOptionPane.showMessageDialog(this,"Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void clearFields(){
        txtName.setText("");
        txtEmail.setText("");
        txtPassword.setText("");
        txtPhone.setText("");
        txtGender.setText("");
        txtDob.setText("");
        txtAddress.setText("");
    }

    private void addLabel(String text,int x,int y){
        JLabel l=new JLabel(text);
        l.setBounds(x,y,120,30);
        add(l);
    }

    private JTextField textField(int x,int y){
        JTextField t=new JTextField();
        t.setBounds(x,y,250,30);
        add(t);
        return t;
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(StudentRegister::new);
    }
}
