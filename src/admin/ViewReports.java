package admin;

import dao.ReportDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.print.PrinterException;
import java.io.FileWriter;
import java.sql.*;

import database.DBConnection;

public class ViewReports extends JFrame {

    private JLabel lblStudents,lblTrainers,lblCourses,lblEnrollments,lblMaterials,lblQuizzes,lblResults;
    private JTable table;
    private DefaultTableModel model;
    private final ReportDAO dao=new ReportDAO();

    public ViewReports(){

        setTitle("LMS Reports");
        setSize(1100,650);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        lblStudents=label(20,20);
        lblTrainers=label(20,50);
        lblCourses=label(20,80);
        lblEnrollments=label(20,110);
        lblMaterials=label(20,140);
        lblQuizzes=label(20,170);
        lblResults=label(20,200);

        JButton btnRefresh=new JButton("Refresh");
        btnRefresh.setBounds(20,250,100,35);
        add(btnRefresh);

        JButton btnStudents=new JButton("Student Report");
        btnStudents.setBounds(130,250,140,35);
        add(btnStudents);

        JButton btnCourses=new JButton("Course Report");
        btnCourses.setBounds(280,250,140,35);
        add(btnCourses);

        JButton btnResults=new JButton("Result Report");
        btnResults.setBounds(430,250,140,35);
        add(btnResults);

        JButton btnExport=new JButton("Export CSV");
        btnExport.setBounds(580,250,120,35);
        add(btnExport);

        JButton btnPrint=new JButton("Print");
        btnPrint.setBounds(710,250,100,35);
        add(btnPrint);

        JButton btnBack=new JButton("Back");
        btnBack.setBounds(820,250,100,35);
        add(btnBack);

        model=new DefaultTableModel();
        table=new JTable(model);
        JScrollPane sp=new JScrollPane(table);
        sp.setBounds(20,310,1040,280);
        add(sp);

        btnRefresh.addActionListener(e->loadDashboard());
        btnStudents.addActionListener(e->loadQuery("SELECT student_id,student_name,email,phone FROM students"));
        btnCourses.addActionListener(e->loadQuery("SELECT c.course_id,c.course_name,c.trainer_id,t.trainer_name,c.fees FROM courses c LEFT JOIN trainers t ON c.trainer_id=t.trainer_id"));
        btnResults.addActionListener(e->loadQuery("SELECT result_id,student_id,course_id,score,percentage,status FROM results"));
        btnExport.addActionListener(e->exportCSV());
        btnPrint.addActionListener(e->printTable());
        btnBack.addActionListener(e->dispose());

        loadDashboard();
        setVisible(true);
    }

    private JLabel label(int x,int y){
        JLabel l=new JLabel();
        l.setBounds(x,y,350,25);
        add(l);
        return l;
    }

    private void loadDashboard(){
        lblStudents.setText("Total Students : "+dao.getTotalStudents());
        lblTrainers.setText("Total Trainers : "+dao.getTotalTrainers());
        lblCourses.setText("Total Courses : "+dao.getTotalCourses());
        lblEnrollments.setText("Total Enrollments : "+dao.getTotalEnrollments());
        lblMaterials.setText("Total Materials : "+dao.getTotalMaterials());
        lblQuizzes.setText("Total Quizzes : "+dao.getTotalQuizzes());
        lblResults.setText("Total Results : "+dao.getTotalResults());
    }

    private void loadQuery(String sql){
        model.setRowCount(0);
        model.setColumnCount(0);
        try{
            Connection con=DBConnection.getConnection();
            if(con==null){
                JOptionPane.showMessageDialog(this,"Database connection failed");
                return;
            }
            PreparedStatement ps=con.prepareStatement(sql);
            ResultSet rs=ps.executeQuery();
            ResultSetMetaData md=rs.getMetaData();
            for(int i=1;i<=md.getColumnCount();i++) model.addColumn(md.getColumnName(i));
            int rowCount=0;
            while(rs.next()){
                Object[] row=new Object[md.getColumnCount()];
                for(int i=1;i<=md.getColumnCount();i++) row[i-1]=rs.getObject(i);
                model.addRow(row);
                rowCount++;
            }
            if(rowCount==0){
                JOptionPane.showMessageDialog(this,"No data found for this report");
            }
            rs.close();
            ps.close();
            con.close();
        }catch(Exception ex){
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this,"Error loading report: "+ex.getMessage());
        }
    }

    private void exportCSV(){
        try(FileWriter fw=new FileWriter("LMS_Report.csv")){
            for(int i=0;i<model.getColumnCount();i++) fw.write(model.getColumnName(i)+",");
            fw.write("\n");
            for(int i=0;i<model.getRowCount();i++){
                for(int j=0;j<model.getColumnCount();j++)
                    fw.write(String.valueOf(model.getValueAt(i,j))+",");
                fw.write("\n");
            }
            JOptionPane.showMessageDialog(this,"Exported to LMS_Report.csv");
        }catch(Exception e){e.printStackTrace();}
    }

    private void printTable(){
        try{
            table.print();
        }catch(PrinterException e){
            e.printStackTrace();
        }
    }
}
