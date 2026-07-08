package dao;

import database.DBConnection;

import java.sql.*;

public class ReportDAO {

    private final Connection con;

    public ReportDAO() {
        con = DBConnection.getConnection();
    }

    private int getCount(String table){
        try(PreparedStatement ps=con.prepareStatement("SELECT COUNT(*) FROM "+table);
            ResultSet rs=ps.executeQuery()){
            if(rs.next()) return rs.getInt(1);
        }catch(Exception e){e.printStackTrace();}
        return 0;
    }

    public int getTotalStudents(){ return getCount("students"); }
    public int getTotalTrainers(){ return getCount("trainers"); }
    public int getTotalCourses(){ return getCount("courses"); }
    public int getTotalEnrollments(){ return getCount("enrollments"); }
    public int getTotalMaterials(){ return getCount("materials"); }
    public int getTotalQuizzes(){ return getCount("quizzes"); }
    public int getTotalResults(){ return getCount("results"); }
}
