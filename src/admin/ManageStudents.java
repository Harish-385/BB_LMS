package admin;

import dao.StudentDAO;
import model.Student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.util.List;

public class ManageStudents extends JFrame {

    private JTextField txtId,txtName,txtEmail,txtPassword,txtPhone,txtGender,txtAddress,txtDob;
    private JTable table;
    private DefaultTableModel model;
    private final StudentDAO dao=new StudentDAO();

    public ManageStudents(){

        setTitle("Student Management");
        setSize(1100,650);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        addLabel("Student ID",20,20); txtId=text(140,20);
        addLabel("Name",20,60); txtName=text(140,60);
        addLabel("Email",20,100); txtEmail=text(140,100);
        addLabel("Password",20,140); txtPassword=text(140,140);
        addLabel("Phone",20,180); txtPhone=text(140,180);
        addLabel("Gender",20,220); txtGender=text(140,220);
        addLabel("Address",20,260); txtAddress=text(140,260);
        addLabel("DOB",20,300); txtDob=text(140,300);

        String[] names={"Add","Update","Delete","Search","Clear","Refresh","Back"};
        int x=20;
        for(String n:names){
            JButton b=new JButton(n);
            b.setBounds(x,360,100,30);
            add(b);
            switch(n){
                case "Add"->b.addActionListener(e->addStudent());
                case "Update"->b.addActionListener(e->updateStudent());
                case "Delete"->b.addActionListener(e->deleteStudent());
                case "Search"->b.addActionListener(e->searchStudent());
                case "Clear"->b.addActionListener(e->clear());
                case "Refresh"->b.addActionListener(e->loadTable());
                case "Back"->b.addActionListener(e->dispose());
            }
            x+=110;
        }

        model=new DefaultTableModel(new String[]{"ID","Name","Email","Password","Phone","Gender","Address","DOB"},0);
        table=new JTable(model);
        JScrollPane sp=new JScrollPane(table);
        sp.setBounds(380,20,690,560);
        add(sp);

        table.addMouseListener(new MouseAdapter(){
            public void mouseClicked(MouseEvent e){
                int r=table.getSelectedRow();
                txtId.setText(model.getValueAt(r,0).toString());
                txtName.setText(model.getValueAt(r,1).toString());
                txtEmail.setText(model.getValueAt(r,2).toString());
                txtPassword.setText(model.getValueAt(r,3).toString());
                txtPhone.setText(model.getValueAt(r,4).toString());
                txtGender.setText(model.getValueAt(r,5).toString());
                txtAddress.setText(model.getValueAt(r,6).toString());
                txtDob.setText(model.getValueAt(r,7).toString());
            }
        });

        loadTable();
        setVisible(true);
    }

    private void addLabel(String t,int x,int y){JLabel l=new JLabel(t);l.setBounds(x,y,120,25);add(l);}
    private JTextField text(int x,int y){JTextField f=new JTextField();f.setBounds(x,y,200,25);add(f);return f;}

    private Student getStudent(){
        Student s=new Student();
        if(!txtId.getText().isBlank()) s.setStudentId(Integer.parseInt(txtId.getText()));
        s.setStudentName(txtName.getText());
        s.setEmail(txtEmail.getText());
        s.setPassword(txtPassword.getText());
        s.setPhone(txtPhone.getText());
        s.setGender(txtGender.getText());
        s.setAddress(txtAddress.getText());
        s.setDob(txtDob.getText());
        return s;
    }

    private void addStudent(){ if(dao.addStudent(getStudent())){msg("Student Added");loadTable();clear();}}
    private void updateStudent(){ if(dao.updateStudent(getStudent())){msg("Student Updated");loadTable();}}
    private void deleteStudent(){ if(!txtId.getText().isBlank()&&dao.deleteStudent(Integer.parseInt(txtId.getText()))){msg("Student Deleted");loadTable();clear();}}
    private void searchStudent(){
        if(txtId.getText().isBlank())return;
        Student s=dao.searchStudent(Integer.parseInt(txtId.getText()));
        if(s==null){msg("Student Not Found");return;}
        txtName.setText(s.getStudentName());
        txtEmail.setText(s.getEmail());
        txtPassword.setText(s.getPassword());
        txtPhone.setText(s.getPhone());
        txtGender.setText(s.getGender());
        txtAddress.setText(s.getAddress());
        txtDob.setText(s.getDob());
    }
    private void loadTable(){
        model.setRowCount(0);
        List<Student> list=dao.getAllStudents();
        for(Student s:list){
            model.addRow(new Object[]{s.getStudentId(),s.getStudentName(),s.getEmail(),s.getPassword(),s.getPhone(),s.getGender(),s.getAddress(),s.getDob()});
        }
    }
    private void clear(){
        txtId.setText("");txtName.setText("");txtEmail.setText("");txtPassword.setText("");
        txtPhone.setText("");txtGender.setText("");txtAddress.setText("");txtDob.setText("");
    }
    private void msg(String m){JOptionPane.showMessageDialog(this,m);}
}
