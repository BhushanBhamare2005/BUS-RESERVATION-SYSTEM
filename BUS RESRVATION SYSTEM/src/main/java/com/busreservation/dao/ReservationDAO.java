package com.busreservation.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.busreservation.model.Reservation;
import com.busreservation.util.DatabaseConnection;

public class ReservationDAO {
    
    /**
     * Book a bus (create reservation)
     */
    public static boolean bookBus(Reservation reservation) {
        String query = "INSERT INTO reservations (user_id, bus_id, number_of_seats, total_fare, seat_numbers, status) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, reservation.getUserId());
            pstmt.setInt(2, reservation.getBusId());
            pstmt.setInt(3, reservation.getNumberOfSeats());
            pstmt.setDouble(4, reservation.getTotalFare());
            pstmt.setString(5, reservation.getSeatNumbers());
            pstmt.setString(6, reservation.getStatus());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error booking bus: " + e.getMessage());
        }
        return false;
    }
    
    /**
     * Get all reservations by user ID
     */
    public static List<Reservation> getReservationsByUserId(int userId) {
        List<Reservation> reservations = new ArrayList<>();
        String query = "SELECT * FROM reservations WHERE user_id = ? ORDER BY reservation_date DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Reservation res = new Reservation(
                    rs.getInt("reservation_id"),
                    rs.getInt("user_id"),
                    rs.getInt("bus_id"),
                    rs.getTimestamp("reservation_date").toLocalDateTime(),
                    rs.getInt("number_of_seats"),
                    rs.getDouble("total_fare"),
                    rs.getString("seat_numbers"),
                    rs.getString("status")
                );
                reservations.add(res);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting reservations: " + e.getMessage());
        }
        return reservations;
    }
    
    /**
     * Get reservation by ID
     */
    public static Reservation getReservationById(int reservationId) {
        String query = "SELECT * FROM reservations WHERE reservation_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, reservationId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new Reservation(
                    rs.getInt("reservation_id"),
                    rs.getInt("user_id"),
                    rs.getInt("bus_id"),
                    rs.getTimestamp("reservation_date").toLocalDateTime(),
                    rs.getInt("number_of_seats"),
                    rs.getDouble("total_fare"),
                    rs.getString("seat_numbers"),
                    rs.getString("status")
                );
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting reservation: " + e.getMessage());
        }
        return null;
    }
    
    /**
     * Cancel reservation
     */
    public static boolean cancelReservation(int reservationId, int busId, int numberOfSeats) {
        String updateReservation = "UPDATE reservations SET status = 'CANCELLED' WHERE reservation_id = ?";
        String updateBusSeats = "UPDATE buses SET available_seats = available_seats + ? WHERE bus_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);
            
            try (PreparedStatement pstmt1 = conn.prepareStatement(updateReservation);
                 PreparedStatement pstmt2 = conn.prepareStatement(updateBusSeats)) {
                
                pstmt1.setInt(1, reservationId);
                pstmt1.executeUpdate();
                
                pstmt2.setInt(1, numberOfSeats);
                pstmt2.setInt(2, busId);
                pstmt2.executeUpdate();
                
                conn.commit();
                return true;
                
            } catch (SQLException e) {
                conn.rollback();
                System.err.println("Error during cancellation: " + e.getMessage());
                return false;
            }
            
        } catch (SQLException e) {
            System.err.println("Error cancelling reservation: " + e.getMessage());
        }
        return false;
    }
    
    /**
     * Get all reservations (Admin function)
     */
    public static List<Reservation> getAllReservations() {
        List<Reservation> reservations = new ArrayList<>();
        String query = "SELECT * FROM reservations ORDER BY reservation_date DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                Reservation res = new Reservation(
                    rs.getInt("reservation_id"),
                    rs.getInt("user_id"),
                    rs.getInt("bus_id"),
                    rs.getTimestamp("reservation_date").toLocalDateTime(),
                    rs.getInt("number_of_seats"),
                    rs.getDouble("total_fare"),
                    rs.getString("seat_numbers"),
                    rs.getString("status")
                );
                reservations.add(res);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting all reservations: " + e.getMessage());
        }
        return reservations;
    }
}
