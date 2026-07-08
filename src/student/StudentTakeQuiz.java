package student;

import dao.QuizDAO;
import dao.ResultDAO;
import dao.StudentDAO;
import model.Quiz;
import model.Result;
import model.Student;

import javax.swing.*;
import java.util.ArrayList;

public class StudentTakeQuiz extends JFrame {

    private JTextArea txtQuestion;
    private JRadioButton a, b, c, d;
    private ButtonGroup group;
    private JLabel lblCount;
    private JButton btnLoad, btnPrev, btnNext, btnSubmit;
    private JTextField txtCourseId;

    private ArrayList<Quiz> quizzes = new ArrayList<>();
    private String[] answers;
    private int index = 0;
    private int studentId = 0;
    private String studentEmail = "";

    public StudentTakeQuiz() {

        setTitle("Take Quiz");
        setSize(750, 550);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel l1 = new JLabel("Course ID");
        l1.setBounds(20, 20, 80, 25);
        add(l1);

        txtCourseId = new JTextField();
        txtCourseId.setBounds(100, 20, 100, 25);
        add(txtCourseId);

        btnLoad = new JButton("Load Quiz");
        btnLoad.setBounds(220, 20, 120, 25);
        add(btnLoad);

        lblCount = new JLabel("Question 0/0");
        lblCount.setBounds(500, 20, 150, 25);
        add(lblCount);

        txtQuestion = new JTextArea();
        txtQuestion.setEditable(false);
        txtQuestion.setLineWrap(true);
        txtQuestion.setWrapStyleWord(true);
        JScrollPane sp = new JScrollPane(txtQuestion);
        sp.setBounds(20, 60, 680, 120);
        add(sp);

        a = new JRadioButton();
        b = new JRadioButton();
        c = new JRadioButton();
        d = new JRadioButton();

        group = new ButtonGroup();
        group.add(a);
        group.add(b);
        group.add(c);
        group.add(d);

        JRadioButton[] arr = {a, b, c, d};
        int y = 200;
        for (JRadioButton r : arr) {
            r.setBounds(40, y, 600, 30);
            add(r);
            y += 40;
        }

        btnPrev = new JButton("Previous");
        btnNext = new JButton("Next");
        btnSubmit = new JButton("Submit Quiz");

        btnPrev.setBounds(120, 400, 120, 35);
        btnNext.setBounds(290, 400, 120, 35);
        btnSubmit.setBounds(460, 400, 120, 35);

        add(btnPrev);
        add(btnNext);
        add(btnSubmit);

        btnLoad.addActionListener(e -> loadQuiz());
        btnPrev.addActionListener(e -> previous());
        btnNext.addActionListener(e -> next());
        btnSubmit.addActionListener(e -> submitQuiz());

        setVisible(true);
    }

    private void loadQuiz() {
        try {
            QuizDAO dao = new QuizDAO();
            quizzes = dao.getQuizByCourse(Integer.parseInt(txtCourseId.getText()));

            if (quizzes.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No quiz available for this course.");
                return;
            }

            answers = new String[quizzes.size()];
            index = 0;
            displayQuestion();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid Course ID");
        }
    }

    private void displayQuestion() {

        Quiz q = quizzes.get(index);

        lblCount.setText("Question " + (index + 1) + "/" + quizzes.size());

        txtQuestion.setText(q.getQuestion());

        a.setText(q.getOptionA());
        b.setText(q.getOptionB());
        c.setText(q.getOptionC());
        d.setText(q.getOptionD());

        group.clearSelection();

        if (answers[index] != null) {

            switch (answers[index]) {
                case "A" -> a.setSelected(true);
                case "B" -> b.setSelected(true);
                case "C" -> c.setSelected(true);
                case "D" -> d.setSelected(true);
            }
        }
    }

    private void saveAnswer() {
        if (quizzes.isEmpty()) return;

        if (a.isSelected()) answers[index] = "A";
        else if (b.isSelected()) answers[index] = "B";
        else if (c.isSelected()) answers[index] = "C";
        else if (d.isSelected()) answers[index] = "D";
    }

    private void next() {
        if (quizzes.isEmpty()) return;
        saveAnswer();
        if (index < quizzes.size() - 1) {
            index++;
            displayQuestion();
        }
    }

    private void previous() {
        if (quizzes.isEmpty()) return;
        saveAnswer();
        if (index > 0) {
            index--;
            displayQuestion();
        }
    }

    private void submitQuiz() {

        if (quizzes.isEmpty()) return;

        saveAnswer();

        int score = 0;

        for (int i = 0; i < quizzes.size(); i++) {

            String ans = answers[i];

            if (ans == null) continue;

            if (ans.equalsIgnoreCase(quizzes.get(i).getCorrectAnswer())) {
                score++;
            }
        }

        double percentage = ((double) score / quizzes.size()) * 100;

        String message = "Quiz Submitted\n\n" +
                "Total Questions : " + quizzes.size() +
                "\nCorrect Answers : " + score +
                "\nPercentage : " + String.format("%.2f", percentage) + "%";

        JOptionPane.showMessageDialog(this, message);

        // TODO: Save result using ResultDAO
    }
}
