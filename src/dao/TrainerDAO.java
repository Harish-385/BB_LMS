package dao;

import database.DBConnection;
import model.Trainer;

import java.sql.*;
import java.util.ArrayList;

public class TrainerDAO {

    private final Connection con;

    public TrainerDAO() {
        con = DBConnection.getConnection();
        if(con == null) {
            System.err.println("Database connection failed!");
        }
    }

    // Add Trainer
    public boolean addTrainer(Trainer trainer) {

        String sql = "INSERT INTO trainers(trainer_name,specialization,qualification,experience,email,phone) VALUES(?,?,?,?,?,?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, trainer.getTrainerName());
            ps.setString(2, trainer.getSpecialization());
            ps.setString(3, trainer.getQualification());
            ps.setInt(4, trainer.getExperience());
            ps.setString(5, trainer.getEmail());
            ps.setString(6, trainer.getPhone());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // View Trainers
    public ArrayList<Trainer> getAllTrainers() {

        ArrayList<Trainer> list = new ArrayList<>();

        String sql = "SELECT * FROM trainers";

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Trainer trainer = new Trainer();

                trainer.setTrainerId(rs.getInt("trainer_id"));
                trainer.setTrainerName(rs.getString("trainer_name"));
                trainer.setSpecialization(rs.getString("specialization"));
                trainer.setQualification(rs.getString("qualification"));
                trainer.setExperience(rs.getInt("experience"));
                trainer.setEmail(rs.getString("email"));
                trainer.setPhone(rs.getString("phone"));

                list.add(trainer);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // Update Trainer
    public boolean updateTrainer(Trainer trainer) {

        String sql = "UPDATE trainers SET trainer_name=?,specialization=?,qualification=?,experience=?,email=?,phone=? WHERE trainer_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, trainer.getTrainerName());
            ps.setString(2, trainer.getSpecialization());
            ps.setString(3, trainer.getQualification());
            ps.setInt(4, trainer.getExperience());
            ps.setString(5, trainer.getEmail());
            ps.setString(6, trainer.getPhone());
            ps.setInt(7, trainer.getTrainerId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Delete Trainer
    public boolean deleteTrainer(int id) {

        String sql = "DELETE FROM trainers WHERE trainer_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Search Trainer
    public Trainer searchTrainer(int id) {

        String sql = "SELECT * FROM trainers WHERE trainer_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Trainer trainer = new Trainer();

                trainer.setTrainerId(rs.getInt("trainer_id"));
                trainer.setTrainerName(rs.getString("trainer_name"));
                trainer.setSpecialization(rs.getString("specialization"));
                trainer.setQualification(rs.getString("qualification"));
                trainer.setExperience(rs.getInt("experience"));
                trainer.setEmail(rs.getString("email"));
                trainer.setPhone(rs.getString("phone"));

                return trainer;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}