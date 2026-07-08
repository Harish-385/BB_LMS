package dao;

import database.DBConnection;
import model.Result;

import java.sql.*;
import java.util.ArrayList;

public class ResultDAO {

    private final Connection con;

    public ResultDAO() {
        con = DBConnection.getConnection();
        if(con == null) {
            System.err.println("Database connection failed!");
        }
    }

    // Save Result
    public boolean saveResult(Result result) {

        String sql = "INSERT INTO results(student_id,course_id,score,percentage,status) VALUES(?,?,?,?,?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, result.getStudentId());
            ps.setInt(2, result.getCourseId());
            ps.setInt(3, result.getScore());
            ps.setDouble(4, result.getPercentage());
            ps.setString(5, result.getStatus());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // View All Results
    public ArrayList<Result> getAllResults() {

        ArrayList<Result> list = new ArrayList<>();

        String sql =
                "SELECT " +
                        "r.result_id, " +
                        "r.student_id, " +
                        "s.student_name, " +
                        "r.course_id, " +
                        "c.course_name, " +
                        "r.score, " +
                        "r.percentage, " +
                        "r.status " +
                        "FROM results r " +
                        "INNER JOIN students s ON r.student_id=s.student_id " +
                        "INNER JOIN courses c ON r.course_id=c.course_id";

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Result result = new Result();

                result.setResultId(rs.getInt("result_id"));
                result.setStudentId(rs.getInt("student_id"));
                result.setStudentName(rs.getString("student_name"));
                result.setCourseId(rs.getInt("course_id"));
                result.setCourseName(rs.getString("course_name"));
                result.setScore(rs.getInt("score"));
                result.setPercentage(rs.getDouble("percentage"));
                result.setStatus(rs.getString("status"));

                list.add(result);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Search Result
    public Result searchResult(int id) {

        String sql =
                "SELECT " +
                        "r.result_id, " +
                        "r.student_id, " +
                        "s.student_name, " +
                        "r.course_id, " +
                        "c.course_name, " +
                        "r.score, " +
                        "r.percentage, " +
                        "r.status " +
                        "FROM results r " +
                        "INNER JOIN students s ON r.student_id=s.student_id " +
                        "INNER JOIN courses c ON r.course_id=c.course_id " +
                        "WHERE r.result_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Result result = new Result();

                result.setResultId(rs.getInt("result_id"));
                result.setStudentId(rs.getInt("student_id"));
                result.setStudentName(rs.getString("student_name"));
                result.setCourseId(rs.getInt("course_id"));
                result.setCourseName(rs.getString("course_name"));
                result.setScore(rs.getInt("score"));
                result.setPercentage(rs.getDouble("percentage"));
                result.setStatus(rs.getString("status"));

                return result;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // Get Results by Student
    public ArrayList<Result> getResultsByStudent(int studentId) {

        ArrayList<Result> list = new ArrayList<>();

        String sql =
                "SELECT " +
                        "r.result_id, " +
                        "r.student_id, " +
                        "r.course_id, " +
                        "c.course_name, " +
                        "r.score, " +
                        "r.percentage, " +
                        "r.status " +
                        "FROM results r " +
                        "INNER JOIN courses c ON r.course_id=c.course_id " +
                        "WHERE r.student_id=? " +
                        "ORDER BY r.result_id DESC";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Result result = new Result();

                result.setResultId(rs.getInt("result_id"));
                result.setStudentId(rs.getInt("student_id"));
                result.setCourseId(rs.getInt("course_id"));
                result.setCourseName(rs.getString("course_name"));
                result.setScore(rs.getInt("score"));
                result.setPercentage(rs.getDouble("percentage"));
                result.setStatus(rs.getString("status"));
                result.setResultDate(java.time.LocalDate.now().toString());

                list.add(result);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}