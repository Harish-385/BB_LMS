package dao;

import database.DBConnection;
import model.Course;

import java.sql.*;
import java.util.ArrayList;

public class CourseDAO {

    private final Connection con;

    public CourseDAO() {
        con = DBConnection.getConnection();
        if(con == null) {
            System.err.println("Database connection failed!");
        }
    }

    // Add Course
    public boolean addCourse(Course course) {

        String sql = "INSERT INTO courses\n" +
                "(course_name,duration,trainer_id,fees,description)\n" +
                "VALUES(?,?,?,?,?)";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, course.getCourseName());
            ps.setString(2, course.getDuration());
            ps.setInt(3,course.getTrainerId());
            ps.setDouble(4, course.getFees());
            ps.setString(5, course.getDescription());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // View Courses
    public ArrayList<Course> getAllCourses() {

        ArrayList<Course> list = new ArrayList<>();

        String sql =
                "SELECT c.course_id,c.course_name,c.duration," +
                        "t.trainer_name,c.fees,c.description,c.trainer_id " +
                        "FROM courses c " +
                        "INNER JOIN trainers t ON c.trainer_id=t.trainer_id";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Course course = new Course();

                course.setCourseId(rs.getInt("course_id"));
                course.setCourseName(rs.getString("course_name"));
                course.setDuration(rs.getString("duration"));
                course.setTrainerName(rs.getString("trainer_name"));
                course.setTrainerId(rs.getInt("trainer_id"));
                course.setFees(rs.getDouble("fees"));
                course.setDescription(rs.getString("description"));

                list.add(course);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Update Course
    public boolean updateCourse(Course course) {

        String sql = "UPDATE courses SET course_name=?, duration=?, trainer_id=?, fees=?, description=? WHERE course_id=?";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, course.getCourseName());
            ps.setString(2, course.getDuration());
            ps.setInt(3, course.getTrainerId());
            ps.setDouble(4, course.getFees());
            ps.setString(5, course.getDescription());
            ps.setInt(6, course.getCourseId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Delete Course
    public boolean deleteCourse(int id) {

        String sql = "DELETE FROM courses WHERE course_id=?";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Search Course
    public Course searchCourse(int id) {

        String sql =
                "SELECT c.course_id,c.course_name,c.duration," +
                        "t.trainer_name,c.fees,c.description,c.trainer_id " +
                        "FROM courses c " +
                        "INNER JOIN trainers t ON c.trainer_id=t.trainer_id " +
                        "WHERE c.course_id=?";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Course course = new Course();

                course.setCourseId(rs.getInt("course_id"));
                course.setCourseName(rs.getString("course_name"));
                course.setDuration(rs.getString("duration"));
                course.setTrainerId(rs.getInt("trainer_id"));
                course.setTrainerName(rs.getString("trainer_name"));
                course.setFees(rs.getDouble("fees"));
                course.setDescription(rs.getString("description"));

                return course;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}