package dao;

import database.DBConnection;
import model.Student;

import java.sql.*;
import java.util.ArrayList;

public class StudentDAO {

    private final Connection con;

    public StudentDAO() {
        con = DBConnection.getConnection();
        if(con == null) {
            System.err.println("Database connection failed!");
        }
    }

    // Student Login
    public boolean loginStudent(String email, String password) {

        String sql = "SELECT * FROM students WHERE email=? AND password=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Get Student Details by Email
    public Student getStudentByEmail(String email) {

        String sql = "SELECT student_id,student_name,email,password,phone,gender,address,dob " +
                "FROM students WHERE email=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapStudent(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // Check Email Exists
    public boolean emailExists(String email) {

        String sql = "SELECT * FROM students WHERE email=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Add Student
    public boolean addStudent(Student student) {

        if (emailExists(student.getEmail())) {
            System.out.println("Email already exists: " + student.getEmail());
            return false;
        }

        String sql = "INSERT INTO students(student_name,email,password,phone,gender,address,dob) VALUES(?,?,?,?,?,?,?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getStudentName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getPassword());
            ps.setString(4, student.getPhone());
            ps.setString(5, student.getGender());
            ps.setString(6, student.getAddress());
            ps.setString(7, student.getDob());

            int result = ps.executeUpdate();
            System.out.println("Insert result: " + result);
            return result > 0;

        } catch (Exception e) {
            System.out.println("Error adding student: " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }

    // View All Students
    public ArrayList<Student> getAllStudents() {

        ArrayList<Student> list = new ArrayList<>();

        String sql = "SELECT * FROM students";

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapStudent(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Update Student
    public boolean updateStudent(Student student) {

        String sql = "UPDATE students SET student_name=?,email=?,password=?,phone=?,gender=?,address=?,dob=? WHERE student_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getStudentName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getPassword());
            ps.setString(4, student.getPhone());
            ps.setString(5, student.getGender());
            ps.setString(6, student.getAddress());
            ps.setString(7, student.getDob());
            ps.setInt(8, student.getStudentId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Delete Student
    public boolean deleteStudent(int id) {

        String sql = "DELETE FROM students WHERE student_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Search Student
    public Student searchStudent(int id) {

        String sql = "SELECT * FROM students WHERE student_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapStudent(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // Change Password
    public boolean changePassword(String email, String newPassword) {

        String sql = "UPDATE students SET password=? WHERE email=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newPassword);
            ps.setString(2, email);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Common ResultSet Mapper
    private Student mapStudent(ResultSet rs) throws SQLException {

        Student s = new Student();

        s.setStudentId(rs.getInt("student_id"));
        s.setStudentName(rs.getString("student_name"));
        s.setEmail(rs.getString("email"));
        s.setPassword(rs.getString("password"));
        s.setPhone(rs.getString("phone"));
        s.setGender(rs.getString("gender"));
        s.setAddress(rs.getString("address"));
        s.setDob(rs.getString("dob"));

        return s;
    }
}
