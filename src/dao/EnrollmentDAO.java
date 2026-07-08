package dao;

import database.DBConnection;
import model.Enrollment;

import java.sql.*;
import java.util.ArrayList;

public class EnrollmentDAO {

    private final Connection con;

    public EnrollmentDAO() {
        con = DBConnection.getConnection();
        if(con == null) {
            System.err.println("Database connection failed!");
        }
    }

    // Enroll Course
    public boolean enrollCourse(Enrollment enrollment) {

        String sql = "INSERT INTO enrollments(student_id,course_id,enrollment_date,status) VALUES(?,?,?,?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, enrollment.getStudentId());
            ps.setInt(2, enrollment.getCourseId());
            ps.setString(3, enrollment.getEnrollmentDate());
            ps.setString(4, enrollment.getStatus());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // View All Enrollments
    public ArrayList<Enrollment> getAllEnrollments() {

        ArrayList<Enrollment> list = new ArrayList<>();

        String sql =
                "SELECT " +
                        "e.enrollment_id, " +
                        "e.student_id, " +
                        "s.student_name, " +
                        "e.course_id, " +
                        "c.course_name, " +
                        "e.enrollment_date, " +
                        "e.status " +
                        "FROM enrollments e " +
                        "INNER JOIN students s ON e.student_id=s.student_id " +
                        "INNER JOIN courses c ON e.course_id=c.course_id";

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Enrollment e = new Enrollment();

                e.setEnrollmentId(rs.getInt("enrollment_id"));
                e.setStudentId(rs.getInt("student_id"));
                e.setStudentName(rs.getString("student_name"));
                e.setCourseId(rs.getInt("course_id"));
                e.setCourseName(rs.getString("course_name"));
                e.setEnrollmentDate(rs.getString("enrollment_date"));
                e.setStatus(rs.getString("status"));

                list.add(e);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Search Enrollment
    public Enrollment searchEnrollment(int id) {

        String sql =
                "SELECT " +
                        "e.enrollment_id, " +
                        "e.student_id, " +
                        "s.student_name, " +
                        "e.course_id, " +
                        "c.course_name, " +
                        "e.enrollment_date, " +
                        "e.status " +
                        "FROM enrollments e " +
                        "INNER JOIN students s ON e.student_id=s.student_id " +
                        "INNER JOIN courses c ON e.course_id=c.course_id " +
                        "WHERE e.enrollment_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Enrollment e = new Enrollment();

                e.setEnrollmentId(rs.getInt("enrollment_id"));
                e.setStudentId(rs.getInt("student_id"));
                e.setStudentName(rs.getString("student_name"));
                e.setCourseId(rs.getInt("course_id"));
                e.setCourseName(rs.getString("course_name"));
                e.setEnrollmentDate(rs.getString("enrollment_date"));
                e.setStatus(rs.getString("status"));

                return e;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // Delete Enrollment
    public boolean deleteEnrollment(int id) {

        String sql = "DELETE FROM enrollments WHERE enrollment_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Get Enrollments by Student
    public ArrayList<Enrollment> getEnrollmentsByStudent(int studentId) {

        ArrayList<Enrollment> list = new ArrayList<>();

        String sql =
                "SELECT " +
                        "e.enrollment_id, " +
                        "e.student_id, " +
                        "e.course_id, " +
                        "c.course_name, " +
                        "e.enrollment_date, " +
                        "e.status " +
                        "FROM enrollments e " +
                        "INNER JOIN courses c ON e.course_id=c.course_id " +
                        "WHERE e.student_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Enrollment e = new Enrollment();

                e.setEnrollmentId(rs.getInt("enrollment_id"));
                e.setStudentId(rs.getInt("student_id"));
                e.setCourseId(rs.getInt("course_id"));
                e.setCourseName(rs.getString("course_name"));
                e.setEnrollmentDate(rs.getString("enrollment_date"));
                e.setStatus(rs.getString("status"));

                list.add(e);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}