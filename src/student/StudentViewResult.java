package student;

import dao.ResultDAO;
import dao.StudentDAO;
import model.Result;
import model.Student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class StudentViewResult extends JFrame {

    private JTable table;
    private DefaultTableModel model;
    private final ResultDAO dao = new ResultDAO();
    private final StudentDAO studentDao = new StudentDAO();
    private String studentEmail;
    private int studentId;

    public StudentViewResult(String email) {

        this.studentEmail = email;
        Student s = studentDao.getStudentByEmail(email);
        if (s != null) {
            this.studentId = s.getStudentId();
        }

        setTitle("View My Results");
        setSize(900, 550);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel lblTitle = new JLabel("My Quiz Results");
        lblTitle.setBounds(20, 10, 200, 25);
        add(lblTitle);

        model = new DefaultTableModel(
                new String[]{"Result ID", "Course ID", "Score", "Total", "Percentage", "Status", "Date"}, 0);

        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 50, 850, 420);
        add(sp);

        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.setBounds(20, 490, 100, 35);
        add(btnRefresh);

        JButton btnAnalysis = new JButton("Show Statistics");
        btnAnalysis.setBounds(130, 490, 150, 35);
        add(btnAnalysis);

        JButton btnBack = new JButton("Back");
        btnBack.setBounds(770, 490, 100, 35);
        add(btnBack);

        btnRefresh.addActionListener(e -> loadResults());
        btnAnalysis.addActionListener(e -> showStatistics());
        btnBack.addActionListener(e -> dispose());

        loadResults();
        setVisible(true);
    }

    private void loadResults() {
        model.setRowCount(0);
        List<Result> list = dao.getResultsByStudent(studentId);

        if (list.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No quiz results found. Take a quiz first!");
            return;
        }

        for (Result r : list) {
            double percentage = (double) r.getScore() / 10 * 100; // Assuming 10 is total questions
            String date = r.getResultDate() != null ? r.getResultDate() : "N/A";
            model.addRow(new Object[]{
                    r.getResultId(),
                    r.getCourseId(),
                    r.getScore(),
                    "10", // Total questions
                    String.format("%.2f", percentage) + "%",
                    r.getStatus(),
                    date
            });
        }
    }

    private void showStatistics() {
        List<Result> list = dao.getResultsByStudent(studentId);

        if (list.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No results to analyze");
            return;
        }

        int totalQuizzes = list.size();
        int totalScore = 0;
        int passCount = 0;

        for (Result r : list) {
            totalScore += r.getScore();
            if (r.getStatus().equalsIgnoreCase("PASS")) {
                passCount++;
            }
        }

        double averageScore = (double) totalScore / totalQuizzes;
        double passPercentage = (double) passCount / totalQuizzes * 100;

        String stats = "Quiz Statistics\n\n" +
                "Total Quizzes Taken: " + totalQuizzes + "\n" +
                "Total Score: " + totalScore + "\n" +
                "Average Score: " + String.format("%.2f", averageScore) + "\n" +
                "Passed Quizzes: " + passCount + "\n" +
                "Pass Percentage: " + String.format("%.2f", passPercentage) + "%\n";

        JOptionPane.showMessageDialog(this, stats, "Quiz Statistics", JOptionPane.INFORMATION_MESSAGE);
    }
}
