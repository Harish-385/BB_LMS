package student;

import dao.EnrollmentDAO;
import model.Enrollment;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.time.LocalDate;
import java.util.List;

public class EnrollCourse extends JFrame {

    private JTextField txtEnrollmentId, txtStudentId, txtCourseId, txtDate, txtStatus;
    private DefaultTableModel model;
    private JTable table;
    private final EnrollmentDAO dao = new EnrollmentDAO();

    public EnrollCourse() {

        setTitle("Course Enrollment");
        setSize(900,550);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        addLabel("Enrollment ID",20,20);
        txtEnrollmentId=textField(140,20);

        addLabel("Student ID",20,60);
        txtStudentId=textField(140,60);

        addLabel("Course ID",20,100);
        txtCourseId=textField(140,100);

        addLabel("Enroll Date",20,140);
        txtDate=textField(140,140);
        txtDate.setText(LocalDate.now().toString());

        addLabel("Status",20,180);
        txtStatus=textField(140,180);
        txtStatus.setText("ACTIVE");

        String[] names={"Enroll","Search","Delete","Clear","Refresh","Back"};
        int x=20;
        for(String n:names){
            JButton b=new JButton(n);
            b.setBounds(x,240,100,35);
            add(b);
            switch(n){
                case "Enroll" -> b.addActionListener(e->enroll());
                case "Search" -> b.addActionListener(e->search());
                case "Delete" -> b.addActionListener(e->deleteEnrollment());
                case "Clear" -> b.addActionListener(e->clear());
                case "Refresh" -> b.addActionListener(e->loadTable());
                case "Back" -> b.addActionListener(e->dispose());
            }
            x+=110;
        }

        model=new DefaultTableModel(
                new String[]{"Enroll ID","Student ID","Course ID","Date","Status"},0);

        table=new JTable(model);
        JScrollPane sp=new JScrollPane(table);
        sp.setBounds(360,20,510,450);
        add(sp);

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e){
                int r=table.getSelectedRow();
                txtEnrollmentId.setText(model.getValueAt(r,0).toString());
                txtStudentId.setText(model.getValueAt(r,1).toString());
                txtCourseId.setText(model.getValueAt(r,2).toString());
                txtDate.setText(model.getValueAt(r,3).toString());
                txtStatus.setText(model.getValueAt(r,4).toString());
            }
        });

        loadTable();
        setVisible(true);
    }

    private void enroll(){
        try{
            Enrollment e=new Enrollment();
            e.setStudentId(Integer.parseInt(txtStudentId.getText()));
            e.setCourseId(Integer.parseInt(txtCourseId.getText()));
            e.setEnrollmentDate(txtDate.getText());
            e.setStatus(txtStatus.getText());

            if(dao.enrollCourse(e)){
                JOptionPane.showMessageDialog(this,"Enrollment Successful");
                loadTable();
                clear();
            }else{
                JOptionPane.showMessageDialog(this,"Enrollment Failed");
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(this,"Enter valid data.");
        }
    }

    private void search(){
        if(txtEnrollmentId.getText().isBlank()) return;
        Enrollment e=dao.searchEnrollment(Integer.parseInt(txtEnrollmentId.getText()));
        if(e==null){
            JOptionPane.showMessageDialog(this,"Enrollment Not Found");
            return;
        }
        txtStudentId.setText(String.valueOf(e.getStudentId()));
        txtCourseId.setText(String.valueOf(e.getCourseId()));
        txtDate.setText(e.getEnrollmentDate());
        txtStatus.setText(e.getStatus());
    }

    private void deleteEnrollment(){
        if(txtEnrollmentId.getText().isBlank()) return;
        if(dao.deleteEnrollment(Integer.parseInt(txtEnrollmentId.getText()))){
            JOptionPane.showMessageDialog(this,"Enrollment Deleted");
            loadTable();
            clear();
        }
    }

    private void loadTable(){
        model.setRowCount(0);
        List<Enrollment> list=dao.getAllEnrollments();
        for(Enrollment e:list){
            model.addRow(new Object[]{
                    e.getEnrollmentId(),
                    e.getStudentId(),
                    e.getCourseId(),
                    e.getEnrollmentDate(),
                    e.getStatus()
            });
        }
    }

    private void clear(){
        txtEnrollmentId.setText("");
        txtStudentId.setText("");
        txtCourseId.setText("");
        txtDate.setText(LocalDate.now().toString());
        txtStatus.setText("ACTIVE");
    }

    private void addLabel(String t,int x,int y){
        JLabel l=new JLabel(t);
        l.setBounds(x,y,110,25);
        add(l);
    }

    private JTextField textField(int x,int y){
        JTextField f=new JTextField();
        f.setBounds(x,y,180,25);
        add(f);
        return f;
    }
}
