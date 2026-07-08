package admin;

import dao.CourseDAO;
import dao.QuizDAO;
import model.Course;
import model.Quiz;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.util.List;

public class AddQuiz extends JFrame {

    private JTextField txtQuizId, txtCourseId, txtQuestion, txtOptionA, txtOptionB, txtOptionC, txtOptionD, txtCorrectAnswer;
    private JTable table;
    private DefaultTableModel model;
    private final QuizDAO dao = new QuizDAO();
    private final CourseDAO courseDao = new CourseDAO();

    public AddQuiz() {

        setTitle("Quiz Management");
        setSize(1100, 700);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel l1 = new JLabel("Quiz ID");
        l1.setBounds(20, 20, 100, 25);
        add(l1);
        txtQuizId = new JTextField();
        txtQuizId.setBounds(130, 20, 180, 25);
        add(txtQuizId);

        JLabel l2 = new JLabel("Course ID");
        l2.setBounds(20, 60, 100, 25);
        add(l2);
        txtCourseId = new JTextField();
        txtCourseId.setBounds(130, 60, 180, 25);
        add(txtCourseId);

        JLabel l3 = new JLabel("Question");
        l3.setBounds(20, 100, 100, 25);
        add(l3);
        txtQuestion = new JTextField();
        txtQuestion.setBounds(130, 100, 180, 25);
        add(txtQuestion);

        JLabel l4 = new JLabel("Option A");
        l4.setBounds(20, 140, 100, 25);
        add(l4);
        txtOptionA = new JTextField();
        txtOptionA.setBounds(130, 140, 180, 25);
        add(txtOptionA);

        JLabel l5 = new JLabel("Option B");
        l5.setBounds(20, 180, 100, 25);
        add(l5);
        txtOptionB = new JTextField();
        txtOptionB.setBounds(130, 180, 180, 25);
        add(txtOptionB);

        JLabel l6 = new JLabel("Option C");
        l6.setBounds(20, 220, 100, 25);
        add(l6);
        txtOptionC = new JTextField();
        txtOptionC.setBounds(130, 220, 180, 25);
        add(txtOptionC);

        JLabel l7 = new JLabel("Option D");
        l7.setBounds(20, 260, 100, 25);
        add(l7);
        txtOptionD = new JTextField();
        txtOptionD.setBounds(130, 260, 180, 25);
        add(txtOptionD);

        JLabel l8 = new JLabel("Correct Answer (A/B/C/D)");
        l8.setBounds(20, 300, 100, 50);
        add(l8);
        txtCorrectAnswer = new JTextField();
        txtCorrectAnswer.setBounds(130, 310, 180, 25);
        add(txtCorrectAnswer);

        String[] names = {"Add", "Update", "Delete", "Search", "Clear", "Refresh", "Back"};
        int x = 20;
        for (String n : names) {
            JButton b = new JButton(n);
            b.setBounds(x, 360, 100, 30);
            add(b);
            switch (n) {
                case "Add" -> b.addActionListener(e -> addQuiz());
                case "Update" -> b.addActionListener(e -> updateQuiz());
                case "Delete" -> b.addActionListener(e -> deleteQuiz());
                case "Search" -> b.addActionListener(e -> searchQuiz());
                case "Clear" -> b.addActionListener(e -> clearFields());
                case "Refresh" -> b.addActionListener(e -> loadTable());
                case "Back" -> b.addActionListener(e -> dispose());
            }
            x += 110;
        }

        model = new DefaultTableModel(
                new String[]{"ID", "Course", "Question", "Option A", "Option B", "Option C", "Option D", "Correct"}, 0);
        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(340, 20, 730, 600);
        add(sp);

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int r = table.getSelectedRow();
                txtQuizId.setText(model.getValueAt(r, 0).toString());
                txtCourseId.setText(model.getValueAt(r, 1).toString());
                txtQuestion.setText(model.getValueAt(r, 2).toString());
                txtOptionA.setText(model.getValueAt(r, 3).toString());
                txtOptionB.setText(model.getValueAt(r, 4).toString());
                txtOptionC.setText(model.getValueAt(r, 5).toString());
                txtOptionD.setText(model.getValueAt(r, 6).toString());
                txtCorrectAnswer.setText(model.getValueAt(r, 7).toString());
            }
        });

        loadTable();
        setVisible(true);
    }

    private Quiz getQuiz() {
        Quiz q = new Quiz();
        if (!txtQuizId.getText().trim().isEmpty())
            q.setQuizId(Integer.parseInt(txtQuizId.getText()));
        q.setCourseId(Integer.parseInt(txtCourseId.getText()));
        q.setQuestion(txtQuestion.getText());
        q.setOptionA(txtOptionA.getText());
        q.setOptionB(txtOptionB.getText());
        q.setOptionC(txtOptionC.getText());
        q.setOptionD(txtOptionD.getText());
        q.setCorrectAnswer(txtCorrectAnswer.getText());
        return q;
    }

    private void addQuiz() {
        try {
            if (dao.addQuiz(getQuiz())) {
                JOptionPane.showMessageDialog(this, "Quiz Added");
                loadTable();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add quiz");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void updateQuiz() {
        try {
            if (dao.updateQuiz(getQuiz())) {
                JOptionPane.showMessageDialog(this, "Quiz Updated");
                loadTable();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update quiz");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void deleteQuiz() {
        if (txtQuizId.getText().isEmpty()) return;
        try {
            if (dao.deleteQuiz(Integer.parseInt(txtQuizId.getText()))) {
                JOptionPane.showMessageDialog(this, "Quiz Deleted");
                loadTable();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete quiz");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void searchQuiz() {
        if (txtQuizId.getText().isEmpty()) return;
        try {
            Quiz q = dao.searchQuiz(Integer.parseInt(txtQuizId.getText()));
            if (q == null) {
                JOptionPane.showMessageDialog(this, "Quiz Not Found");
                return;
            }
            txtCourseId.setText(String.valueOf(q.getCourseId()));
            txtQuestion.setText(q.getQuestion());
            txtOptionA.setText(q.getOptionA());
            txtOptionB.setText(q.getOptionB());
            txtOptionC.setText(q.getOptionC());
            txtOptionD.setText(q.getOptionD());
            txtCorrectAnswer.setText(q.getCorrectAnswer());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void loadTable() {
        model.setRowCount(0);
        List<Quiz> list = dao.getAllQuizzes();
        for (Quiz q : list) {
            Course c = courseDao.searchCourse(q.getCourseId());
            String courseName = c != null ? c.getCourseName() : "Unknown";
            model.addRow(new Object[]{
                    q.getQuizId(),
                    courseName,
                    q.getQuestion(),
                    q.getOptionA(),
                    q.getOptionB(),
                    q.getOptionC(),
                    q.getOptionD(),
                    q.getCorrectAnswer()
            });
        }
    }

    private void clearFields() {
        txtQuizId.setText("");
        txtCourseId.setText("");
        txtQuestion.setText("");
        txtOptionA.setText("");
        txtOptionB.setText("");
        txtOptionC.setText("");
        txtOptionD.setText("");
        txtCorrectAnswer.setText("");
    }
}
