package dao;

import database.DBConnection;
import model.Quiz;

import java.sql.*;
import java.util.ArrayList;

public class QuizDAO {

    private final Connection con;

    public QuizDAO() {
        con = DBConnection.getConnection();
        if(con == null) {
            System.err.println("Database connection failed!");
        }
    }

    // Add Quiz
    public boolean addQuiz(Quiz quiz) {

        String sql = "INSERT INTO quizzes(course_id,question,option_a,option_b,option_c,option_d,correct_answer) VALUES(?,?,?,?,?,?,?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, quiz.getCourseId());
            ps.setString(2, quiz.getQuestion());
            ps.setString(3, quiz.getOptionA());
            ps.setString(4, quiz.getOptionB());
            ps.setString(5, quiz.getOptionC());
            ps.setString(6, quiz.getOptionD());
            ps.setString(7, quiz.getCorrectAnswer());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // View All Quizzes
    public ArrayList<Quiz> getAllQuizzes() {

        ArrayList<Quiz> list = new ArrayList<>();

        String sql =
                "SELECT " +
                        "q.quiz_id, " +
                        "q.course_id, " +
                        "c.course_name, " +
                        "q.question, " +
                        "q.option_a, " +
                        "q.option_b, " +
                        "q.option_c, " +
                        "q.option_d, " +
                        "q.correct_answer " +
                        "FROM quizzes q " +
                        "INNER JOIN courses c ON q.course_id=c.course_id";

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapQuiz(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Search Quiz
    public Quiz searchQuiz(int id) {

        String sql =
                "SELECT " +
                        "q.quiz_id, " +
                        "q.course_id, " +
                        "c.course_name, " +
                        "q.question, " +
                        "q.option_a, " +
                        "q.option_b, " +
                        "q.option_c, " +
                        "q.option_d, " +
                        "q.correct_answer " +
                        "FROM quizzes q " +
                        "INNER JOIN courses c ON q.course_id=c.course_id " +
                        "WHERE q.quiz_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapQuiz(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // Update Quiz
    public boolean updateQuiz(Quiz quiz) {

        String sql = "UPDATE quizzes SET course_id=?,question=?,option_a=?,option_b=?,option_c=?,option_d=?,correct_answer=? WHERE quiz_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, quiz.getCourseId());
            ps.setString(2, quiz.getQuestion());
            ps.setString(3, quiz.getOptionA());
            ps.setString(4, quiz.getOptionB());
            ps.setString(5, quiz.getOptionC());
            ps.setString(6, quiz.getOptionD());
            ps.setString(7, quiz.getCorrectAnswer());
            ps.setInt(8, quiz.getQuizId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Delete Quiz
    public boolean deleteQuiz(int id) {

        String sql = "DELETE FROM quizzes WHERE quiz_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Get Quiz by Course
    public ArrayList<Quiz> getQuizByCourse(int courseId) {

        ArrayList<Quiz> list = new ArrayList<>();

        String sql =
                "SELECT " +
                        "q.quiz_id, " +
                        "q.course_id, " +
                        "c.course_name, " +
                        "q.question, " +
                        "q.option_a, " +
                        "q.option_b, " +
                        "q.option_c, " +
                        "q.option_d, " +
                        "q.correct_answer " +
                        "FROM quizzes q " +
                        "INNER JOIN courses c ON q.course_id=c.course_id " +
                        "WHERE q.course_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, courseId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapQuiz(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ResultSet Mapper
    private Quiz mapQuiz(ResultSet rs) throws SQLException {

        Quiz quiz = new Quiz();

        quiz.setQuizId(rs.getInt("quiz_id"));
        quiz.setCourseId(rs.getInt("course_id"));
        quiz.setCourseName(rs.getString("course_name"));
        quiz.setQuestion(rs.getString("question"));
        quiz.setOptionA(rs.getString("option_a"));
        quiz.setOptionB(rs.getString("option_b"));
        quiz.setOptionC(rs.getString("option_c"));
        quiz.setOptionD(rs.getString("option_d"));
        quiz.setCorrectAnswer(rs.getString("correct_answer"));

        return quiz;
    }
}