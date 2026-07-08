package student;

import javax.swing.*;

public class StudentDashboard extends JFrame {

    private String studentEmail;

    public StudentDashboard(String email){

        this.studentEmail = email;

        setTitle("Student Dashboard");
        setSize(500,500);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel title=new JLabel("WELCOME STUDENT");
        title.setBounds(150,20,220,30);
        add(title);

        JLabel lblEmail=new JLabel("Logged in: "+email);
        lblEmail.setBounds(120,60,250,25);
        add(lblEmail);

        JButton btnCourses=new JButton("View Courses");
        JButton btnEnroll=new JButton("Enroll Course");
        JButton btnMaterials=new JButton("Download Materials");
        JButton btnQuiz=new JButton("Take Quiz");
        JButton btnResult=new JButton("View Results");
        JButton btnLogout=new JButton("Logout");

        JButton[] buttons={btnCourses,btnEnroll,btnMaterials,btnQuiz,btnResult,btnLogout};
        int y=110;
        for(JButton b:buttons){
            b.setBounds(140,y,200,40);
            add(b);
            y+=55;
        }

        btnCourses.addActionListener(e -> new ViewCourses());

        btnEnroll.addActionListener(e -> new StudentEnrollCourse(studentEmail));

        btnMaterials.addActionListener(e -> new StudentDownloadMaterial());

        btnQuiz.addActionListener(e -> new StudentTakeQuiz());

        btnResult.addActionListener(e -> new StudentViewResult(studentEmail));

        btnLogout.addActionListener(e->{
            dispose();
            new StudentLogin();
        });

        setVisible(true);
    }
}
