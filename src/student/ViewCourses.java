package student;

import dao.CourseDAO;
import model.Course;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.util.List;

public class ViewCourses extends JFrame {

    private JTextField txtCourseId;
    private JTable table;
    private DefaultTableModel model;
    private final CourseDAO dao = new CourseDAO();

    public ViewCourses() {

        setTitle("Available Courses");
        setSize(950,550);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel lblId = new JLabel("Course ID");
        lblId.setBounds(20,20,80,25);
        add(lblId);

        txtCourseId = new JTextField();
        txtCourseId.setBounds(100,20,120,25);
        add(txtCourseId);

        JButton btnSearch = new JButton("Search");
        btnSearch.setBounds(20,60,100,30);
        add(btnSearch);

        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.setBounds(130,60,100,30);
        add(btnRefresh);

        JButton btnBack = new JButton("Back");
        btnBack.setBounds(240,60,100,30);
        add(btnBack);

        model = new DefaultTableModel(
                new String[]{"Course ID","Course Name","Duration","Trainer","Fees","Description"},0);

        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20,110,900,380);
        add(sp);

        btnSearch.addActionListener(e -> searchCourse());
        btnRefresh.addActionListener(e -> loadCourses());
        btnBack.addActionListener(e -> dispose());

        loadCourses();

        setVisible(true);
    }

    private void loadCourses() {
        model.setRowCount(0);

        List<Course> list = dao.getAllCourses();

        for (Course c : list) {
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

    private void searchCourse() {

        if (txtCourseId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,"Enter Course ID");
            return;
        }

        try {

            Course c = dao.searchCourse(Integer.parseInt(txtCourseId.getText()));

            model.setRowCount(0);

            if (c == null) {
                JOptionPane.showMessageDialog(this,"Course Not Found");
                return;
            }

            model.addRow(new Object[]{
                    c.getCourseId(),
                    c.getCourseName(),
                    c.getDuration(),
                    c.getTrainerName(),
                    c.getFees(),
                    c.getDescription()
            });

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,"Invalid Course ID");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ViewCourses::new);
    }
}
