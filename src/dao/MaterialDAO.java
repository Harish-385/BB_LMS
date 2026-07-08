package dao;

import database.DBConnection;
import model.Material;

import java.sql.*;
import java.util.ArrayList;

public class MaterialDAO {

    private final Connection con;

    public MaterialDAO() {
        con = DBConnection.getConnection();
        if(con == null) {
            System.err.println("Database connection failed!");
        }
    }

    // Add Material
    public boolean addMaterial(Material material) {

        String sql = "INSERT INTO materials(course_id,title,file_name,upload_date) VALUES(?,?,?,?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, material.getCourseId());
            ps.setString(2, material.getTitle());
            ps.setString(3, material.getFileName());
            ps.setString(4, material.getUploadDate());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // View All Materials
    public ArrayList<Material> getAllMaterials() {

        ArrayList<Material> list = new ArrayList<>();

        String sql =
                "SELECT " +
                        "m.material_id, " +
                        "m.course_id, " +
                        "c.course_name, " +
                        "m.title, " +
                        "m.file_name, " +
                        "m.upload_date " +
                        "FROM materials m " +
                        "INNER JOIN courses c ON m.course_id=c.course_id";

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapMaterial(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // Search Material
    public Material searchMaterial(int id) {

        String sql =
                "SELECT " +
                        "m.material_id, " +
                        "m.course_id, " +
                        "c.course_name, " +
                        "m.title, " +
                        "m.file_name, " +
                        "m.upload_date " +
                        "FROM materials m " +
                        "INNER JOIN courses c ON m.course_id=c.course_id " +
                        "WHERE m.material_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapMaterial(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Update Material
    public boolean updateMaterial(Material material) {

        String sql = "UPDATE materials SET course_id=?,title=?,file_name=?,upload_date=? WHERE material_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, material.getCourseId());
            ps.setString(2, material.getTitle());
            ps.setString(3, material.getFileName());
            ps.setString(4, material.getUploadDate());
            ps.setInt(5, material.getMaterialId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Delete Material
    public boolean deleteMaterial(int id) {

        String sql = "DELETE FROM materials WHERE material_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Materials by Course
    public ArrayList<Material> getMaterialsByCourse(int courseId) {

        ArrayList<Material> list = new ArrayList<>();

        String sql =
                "SELECT " +
                        "m.material_id, " +
                        "m.course_id, " +
                        "c.course_name, " +
                        "m.title, " +
                        "m.file_name, " +
                        "m.upload_date " +
                        "FROM materials m " +
                        "INNER JOIN courses c ON m.course_id=c.course_id " +
                        "WHERE m.course_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, courseId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapMaterial(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // ResultSet Mapper
    private Material mapMaterial(ResultSet rs) throws SQLException {

        Material material = new Material();

        material.setMaterialId(rs.getInt("material_id"));
        material.setCourseId(rs.getInt("course_id"));
        material.setCourseName(rs.getString("course_name"));
        material.setTitle(rs.getString("title"));
        material.setFileName(rs.getString("file_name"));
        material.setUploadDate(rs.getString("upload_date"));

        return material;
    }
}