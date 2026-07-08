package admin;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {

    JButton addCourse;
    JButton addTrainer;
    JButton manageStudents;
    JButton uploadMaterial;
    JButton addQuiz;
    JButton reports;
    JButton logout;

    public AdminDashboard(){

        setTitle("Admin Dashboard");

        setSize(600,500);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new GridLayout(7,1,10,10));

        addCourse = new JButton("Add Course");

        addTrainer = new JButton("Add Trainer");

        manageStudents = new JButton("Manage Students");

        uploadMaterial = new JButton("Upload Material");

        addQuiz = new JButton("Add Quiz");

        reports = new JButton("View Reports");

        logout = new JButton("Logout");

        add(addCourse);

        add(addTrainer);

        add(manageStudents);

        add(uploadMaterial);

        add(addQuiz);

        add(reports);

        add(logout);

        addCourse.addActionListener(e->{

            new AddCourse();

        });

        addTrainer.addActionListener(e->{

            new AddTrainer();

        });

        manageStudents.addActionListener(e->{

            new ManageStudents();

        });

        uploadMaterial.addActionListener(e->{

            new UploadMaterial();

        });

        addQuiz.addActionListener(e->{

            new AddQuiz();

        });

        reports.addActionListener(e->{

            new ViewReports();

        });

        logout.addActionListener(e->{

            dispose();

            new AdminLogin();

        });

        setVisible(true);

    }

}