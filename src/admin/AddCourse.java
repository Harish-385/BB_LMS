package admin;

import dao.CourseDAO;
import model.Course;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.util.List;

public class AddCourse extends JFrame {

    private JTextField txtId, txtCourseName, txtDuration,
            txtTrainer, txtFees, txtDescription;

    private JButton btnAdd, btnUpdate, btnDelete,
            btnSearch, btnClear, btnRefresh, btnBack;

    private JTable table;
    private DefaultTableModel model;

    private final CourseDAO dao = new CourseDAO();

    public AddCourse() {

        setTitle("Course Management");
        setSize(1000,600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(null);

        JLabel l1=new JLabel("Course ID"); l1.setBounds(20,20,100,25); add(l1);
        txtId=new JTextField(); txtId.setBounds(130,20,180,25); add(txtId);

        JLabel l2=new JLabel("Course Name"); l2.setBounds(20,60,100,25); add(l2);
        txtCourseName=new JTextField(); txtCourseName.setBounds(130,60,180,25); add(txtCourseName);

        JLabel l3=new JLabel("Duration"); l3.setBounds(20,100,100,25); add(l3);
        txtDuration=new JTextField(); txtDuration.setBounds(130,100,180,25); add(txtDuration);

        JLabel l4=new JLabel("Trainer"); l4.setBounds(20,140,100,25); add(l4);
        txtTrainer=new JTextField(); txtTrainer.setBounds(130,140,180,25); add(txtTrainer);

        JLabel l5=new JLabel("Fees"); l5.setBounds(20,180,100,25); add(l5);
        txtFees=new JTextField(); txtFees.setBounds(130,180,180,25); add(txtFees);

        JLabel l6=new JLabel("Description"); l6.setBounds(20,220,100,25); add(l6);
        txtDescription=new JTextField(); txtDescription.setBounds(130,220,180,25); add(txtDescription);

        btnAdd=new JButton("Add");
        btnUpdate=new JButton("Update");
        btnDelete=new JButton("Delete");
        btnSearch=new JButton("Search");
        btnClear=new JButton("Clear");
        btnRefresh=new JButton("Refresh");
        btnBack=new JButton("Back");

        JButton[] buttons={btnAdd,btnUpdate,btnDelete,btnSearch,btnClear,btnRefresh,btnBack};
        int x=20;
        for(JButton b:buttons){
            b.setBounds(x,280,100,30);
            add(b);
            x+=110;
        }

        model=new DefaultTableModel(
                new String[]{"ID","Course","Duration","Trainer","Fees","Description"},0);
        table=new JTable(model);
        JScrollPane sp=new JScrollPane(table);
        sp.setBounds(340,20,630,500);
        add(sp);

        loadTable();

        btnAdd.addActionListener(e->addCourse());
        btnUpdate.addActionListener(e->updateCourse());
        btnDelete.addActionListener(e->deleteCourse());
        btnSearch.addActionListener(e->searchCourse());
        btnClear.addActionListener(e->clearFields());
        btnRefresh.addActionListener(e->loadTable());
        btnBack.addActionListener(e->dispose());

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e){
                int r=table.getSelectedRow();
                txtId.setText(model.getValueAt(r,0).toString());
                txtCourseName.setText(model.getValueAt(r,1).toString());
                txtDuration.setText(model.getValueAt(r,2).toString());
                txtTrainer.setText(model.getValueAt(r,3).toString());
                txtFees.setText(model.getValueAt(r,4).toString());
                txtDescription.setText(model.getValueAt(r,5).toString());
            }
        });

        setVisible(true);
    }

    private Course getCourse(){
        Course c=new Course();
        if(!txtId.getText().trim().isEmpty())
            c.setCourseId(Integer.parseInt(txtId.getText()));
        c.setCourseName(txtCourseName.getText());
        c.setDuration(txtDuration.getText());
        c.setTrainerName(txtTrainer.getText());
        c.setFees(Double.parseDouble(txtFees.getText()));
        c.setDescription(txtDescription.getText());
        return c;
    }

    private void addCourse(){
        if(dao.addCourse(getCourse())){
            JOptionPane.showMessageDialog(this,"Course Added");
            loadTable();
            clearFields();
        }
    }

    private void updateCourse(){
        if(dao.updateCourse(getCourse())){
            JOptionPane.showMessageDialog(this,"Course Updated");
            loadTable();
        }
    }

    private void deleteCourse(){
        if(txtId.getText().isEmpty()) return;
        if(dao.deleteCourse(Integer.parseInt(txtId.getText()))){
            JOptionPane.showMessageDialog(this,"Course Deleted");
            loadTable();
            clearFields();
        }
    }

    private void searchCourse(){
        if(txtId.getText().isEmpty()) return;
        Course c=dao.searchCourse(Integer.parseInt(txtId.getText()));
        if(c==null){
            JOptionPane.showMessageDialog(this,"Course Not Found");
            return;
        }
        txtCourseName.setText(c.getCourseName());
        txtDuration.setText(c.getDuration());
        txtTrainer.setText(c.getTrainerName());
        txtFees.setText(String.valueOf(c.getFees()));
        txtDescription.setText(c.getDescription());
    }

    private void loadTable(){
        model.setRowCount(0);
        List<Course> list=dao.getAllCourses();
        for(Course c:list){
            model.addRow(new Object[]{
                    c.getCourseId(),
                    c.getCourseName(),
                    c.getDuration(),
                    c.getTrainerName(),
                    c.getFees(),
                    c.getDescription()
            });
        }
    }

    private void clearFields(){
        txtId.setText("");
        txtCourseName.setText("");
        txtDuration.setText("");
        txtTrainer.setText("");
        txtFees.setText("");
        txtDescription.setText("");
    }
}
