package com.train;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TrainDao {
    private Connection con = DBConnection.getConnection();

    // Add a new train
    public void addTrain(Train train) {
        try {
            String sql = "INSERT INTO trains VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, train.getTrainNo());
            pst.setString(2, train.getTrainName());
            pst.setString(3, train.getSource());
            pst.setString(4, train.getDestination());
            pst.setDouble(5, train.getPrice());
            pst.executeUpdate();
            System.out.println("✅ Train added successfully!");
        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("⚠️ Train number already exists!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Get all trains
    public List<Train> getAllTrains() {
        List<Train> trainList = new ArrayList<>();
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM trains");
            while (rs.next()) {
                Train t = new Train(
                        rs.getInt("train_no"),
                        rs.getString("train_name"),
                        rs.getString("source"),
                        rs.getString("destination"),
                        rs.getDouble("price")
                );
                trainList.add(t);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return trainList;
    }

    // Find a train by number
    public Train getTrainByNumber(int trainNo) {
        Train train = null;
        try {
            String sql = "SELECT * FROM trains WHERE train_no = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, trainNo);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                train = new Train(
                        rs.getInt("train_no"),
                        rs.getString("train_name"),
                        rs.getString("source"),
                        rs.getString("destination"),
                        rs.getDouble("price")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return train;
    }
}
