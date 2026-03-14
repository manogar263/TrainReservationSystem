package com.train;
import java.sql.*;

public class TicketDao {
    public void bookTicket(Ticket ticket) {
        try (Connection conn = DBConnection.getConnection()) {
            // ✅ 1. Correct SQL query
            String sql = "INSERT INTO tickets (train_no, passenger_name, seats, total_amount, payment_status) VALUES (?, ?, ?, ?, ?)";
            
            // ✅ 2. Prepare the statement
            PreparedStatement ps = conn.prepareStatement(sql);
            
            // ✅ 3. Set values for each placeholder (this is where setters go!)
            ps.setInt(1, ticket.getTrainNo());             // train_no
            ps.setString(2, ticket.getPassengerName());    // passenger_name
            ps.setInt(3, ticket.getSeats());               // seats
            ps.setDouble(4, ticket.getTotalAmount());      // total_amount
            ps.setString(5, ticket.getPaymentStatus());    // payment_status
            
            // ✅ 4. Execute the SQL command
            ps.executeUpdate();
            System.out.println("✅ Ticket booked successfully!");
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
