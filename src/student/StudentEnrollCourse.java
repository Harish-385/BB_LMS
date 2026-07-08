package student;

import dao.CourseDAO;
import dao.StudentDAO;
import dao.EnrollmentDAO;
import model.Course;
import model.Student;
import model.Enrollment;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDate;
import java.util.List;

public class StudentEnrollCourse extends JFrame {

    private JTable tableAvailable, tableEnrolled;
    private DefaultTableModel modelAvailable, modelEnrolled;
    private final CourseDAO courseDao = new CourseDAO();
    private final StudentDAO studentDao = new StudentDAO();
    private final EnrollmentDAO enrollmentDao = new EnrollmentDAO();
    private String studentEmail;
    private int studentId;

    public StudentEnrollCourse(String email) {

        this.studentEmail = email;
        Student s = studentDao.getStudentByEmail(email);
        if(s != null) {
            this.studentId = s.getStudentId();
        }

        setTitle("Enroll Courses");
        setSize(1200, 600);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Available Courses Section
        JLabel lblAvailable = new JLabel("Available Courses");
        lblAvailable.setBounds(20, 10, 150, 25);
        add(lblAvailable);

        modelAvailable = new DefaultTableModel(
                new String[]{"ID", "Course", "Duration", "Trainer", "Fees"},0);
        tableAvailable = new JTable(modelAvailable);
        JScrollPane spAvailable = new JScrollPane(tableAvailable);
        spAvailable.setBounds(20, 40, 550, 450);
        add(spAvailable);

        JButton btnEnroll = new JButton("Enroll Selected");
        btnEnroll.setBounds(20, 510, 130, 35);
        add(btnEnroll);

        // Enrolled Courses Section
        JLabel lblEnrolled = new JLabel("My Enrolled Courses");
        lblEnrolled.setBounds(630, 10, 150, 25);
        add(lblEnrolled);

        modelEnrolled = new DefaultTableModel(
                new String[]{"Enroll ID", "Course ID", "Course", "Date", "Status"},0);
        tableEnrolled = new JTable(modelEnrolled);
        JScrollPane spEnrolled = new JScrollPane(tableEnrolled);
        spEnrolled.setBounds(630, 40, 550, 450);
        add(spEnrolled);

        JButton btnUnenroll = new JButton("Unenroll Selected");
        btnUnenroll.setBounds(630, 510, 130, 35);
        add(btnUnenroll);

        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.setBounds(770, 510, 100, 35);
        add(btnRefresh);

        JButton btnBack = new JButton("Back");
        btnBack.setBounds(900, 510, 100, 35);
        add(btnBack);

        btnEnroll.addActionListener(e -> enrollCourse());
        btnUnenroll.addActionListener(e -> unenrollCourse());
        btnRefresh.addActionListener(e -> loadData());
        btnBack.addActionListener(e -> dispose());

        loadData();
        setVisible(true);
    }

    private void loadData() {
        loadAvailableCourses();
        loadEnrolledCourses();
    }

    private void loadAvailableCourses() {
        modelAvailable.setRowCount(0);
        List<Course> courses = courseDao.getAllCourses();
        for(Course c : courses) {
            modelAvailable.addRow(new Object[]{
                    c.getCourseId(),
                    c.getCourseName(),
                    c.getDuration(),
                    c.getTrainerId(),
                    c.getFees()
            });
        }
    }

    private void loadEnrolledCourses() {
        modelEnrolled.setRowCount(0);
        List<Enrollment> enrollments = enrollmentDao.getEnrollmentsByStudent(studentId);
        for(Enrollment e : enrollments) {
            Course c = courseDao.searchCourse(e.getCourseId());
            String courseName = c != null ? c.getCourseName() : "Unknown";
            modelEnrolled.addRow(new Object[]{
                    e.getEnrollmentId(),
                    e.getCourseId(),
                    courseName,
                    e.getEnrollmentDate(),
                    e.getStatus()
            });
        }
    }

    private void enrollCourse() {
        int row = tableAvailable.getSelectedRow();
        if(row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a course to enroll");
            return;
        }

        int courseId = (int) modelAvailable.getValueAt(row, 0);

        try {
            Enrollment e = new Enrollment();
            e.setStudentId(studentId);
            e.setCourseId(courseId);
            e.setEnrollmentDate(LocalDate.now().toString());
            e.setStatus("ACTIVE");

            if(enrollmentDao.enrollCourse(e)) {
                JOptionPane.showMessageDialog(this, "Enrollment Successful!");
                loadData();
            } else {
                JOptionPane.showMessageDialog(this, "Already enrolled or enrollment failed");
            }
        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void unenrollCourse() {
        int row = tableEnrolled.getSelectedRow();
        if(row == -1) {
            JOptionPane.showMessageDialog(this, "Please select an enrollment to remove");
            return;
        }

        int enrollmentId = (int) modelEnrolled.getValueAt(row, 0);

        try {
            if(enrollmentDao.deleteEnrollment(enrollmentId)) {
                JOptionPane.showMessageDialog(this, "Unenrolled Successfully!");
                loadData();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to unenroll");
            }
        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}
