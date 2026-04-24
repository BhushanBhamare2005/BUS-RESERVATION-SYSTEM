package com.busreservation.dao;

import com.busreservation.model.Bus;
import com.busreservation.util.DatabaseConnection;
import java.sql.*;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class BusDAO {
    
    /**
     * Parse LocalTime from SQLite (stored as TEXT)
     */
    private static LocalTime parseTime(String timeStr) {
        try {
            if (timeStr != null && !timeStr.isEmpty()) {
                return LocalTime.parse(timeStr);
            }
        } catch (Exception e) {
            System.err.println("Error parsing time: " + timeStr + " - " + e.getMessage());
        }
        return LocalTime.of(0, 0); // Default to 00:00
    }
    
    /**
     * Get all buses
     */
    public static List<Bus> getAllBuses() {
        List<Bus> buses = new ArrayList<>();
        String query = "SELECT * FROM buses";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                Bus bus = new Bus(
                    rs.getInt("bus_id"),
                    rs.getString("bus_name"),
                    rs.getString("bus_number"),
                    rs.getString("source"),
                    rs.getString("destination"),
                    parseTime(rs.getString("departure_time")),
                    parseTime(rs.getString("arrival_time")),
                    rs.getInt("total_seats"),
                    rs.getInt("available_seats"),
                    rs.getDouble("fare"),
                    rs.getString("bus_type")
                );
                buses.add(bus);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Error getting all buses: " + e.getMessage());
            e.printStackTrace();
        }
        return buses;
    }
    
    /**
     * Search buses by source and destination
     */
    public static List<Bus> searchBuses(String source, String destination) {
        List<Bus> buses = new ArrayList<>();
        String query = "SELECT * FROM buses WHERE source = ? AND destination = ? AND available_seats > 0";
        
        try {
            Connection conn = DatabaseConnection.getConnection();
            if (conn == null) {
                System.err.println("❌ Database connection is null!");
                return buses;
            }
            
            System.out.println("DEBUG: Searching buses from " + source + " to " + destination);
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, source);
            pstmt.setString(2, destination);
            
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Bus bus = new Bus(
                    rs.getInt("bus_id"),
                    rs.getString("bus_name"),
                    rs.getString("bus_number"),
                    rs.getString("source"),
                    rs.getString("destination"),
                    parseTime(rs.getString("departure_time")),
                    parseTime(rs.getString("arrival_time")),
                    rs.getInt("total_seats"),
                    rs.getInt("available_seats"),
                    rs.getDouble("fare"),
                    rs.getString("bus_type")
                );
                buses.add(bus);
            }
            
            System.out.println("DEBUG: Found " + buses.size() + " buses");
            pstmt.close();
            
        } catch (SQLException e) {
            System.err.println("❌ Error searching buses: " + e.getMessage());
            e.printStackTrace();
        }
        return buses;
    }
    
    /**
     * Get bus by ID
     */
    public static Bus getBusById(int busId) {
        String query = "SELECT * FROM buses WHERE bus_id = ?";
        
        try {
            Connection conn = DatabaseConnection.getConnection();
            if (conn == null) {
                System.err.println("❌ Database connection is null!");
                return null;
            }
            
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, busId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Bus bus = new Bus(
                    rs.getInt("bus_id"),
                    rs.getString("bus_name"),
                    rs.getString("bus_number"),
                    rs.getString("source"),
                    rs.getString("destination"),
                    parseTime(rs.getString("departure_time")),
                    parseTime(rs.getString("arrival_time")),
                    rs.getInt("total_seats"),
                    rs.getInt("available_seats"),
                    rs.getDouble("fare"),
                    rs.getString("bus_type")
                );
                pstmt.close();
                return bus;
            }
            pstmt.close();
            
        } catch (SQLException e) {
            System.err.println("❌ Error getting bus: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
    
    /**
     * Update available seats when booking
     */
    public static boolean updateAvailableSeats(int busId, int seatsToBook) {
        String query = "UPDATE buses SET available_seats = available_seats - ? WHERE bus_id = ? AND available_seats >= ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, seatsToBook);
            pstmt.setInt(2, busId);
            pstmt.setInt(3, seatsToBook);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating available seats: " + e.getMessage());
        }
        return false;
    }
    
    /**
     * Add new bus (Admin function)
     */
    public static boolean addBus(Bus bus) {
        String query = "INSERT INTO buses (bus_name, bus_number, source, destination, departure_time, arrival_time, total_seats, available_seats, fare, bus_type) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try {
            Connection conn = DatabaseConnection.getConnection();
            if (conn == null) {
                System.err.println("❌ Database connection is null!");
                return false;
            }
            
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, bus.getBusName());
            pstmt.setString(2, bus.getBusNumber());
            pstmt.setString(3, bus.getSource());
            pstmt.setString(4, bus.getDestination());
            pstmt.setString(5, bus.getDepartureTime().toString());
            pstmt.setString(6, bus.getArrivalTime().toString());
            pstmt.setInt(7, bus.getTotalSeats());
            pstmt.setInt(8, bus.getAvailableSeats());
            pstmt.setDouble(9, bus.getFare());
            pstmt.setString(10, bus.getBusType());
            
            int rowsAffected = pstmt.executeUpdate();
            pstmt.close();
            System.out.println("✓ Bus added successfully!");
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Error adding bus: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
    
    /**
     * Get all unique sources
     */
    public static List<String> getAllSources() {
        List<String> sources = new ArrayList<>();
        String query = "SELECT DISTINCT source FROM buses ORDER BY source";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                sources.add(rs.getString("source"));
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting sources: " + e.getMessage());
        }
        return sources;
    }
    
    /**
     * Get all destinations
     */
    public static List<String> getAllDestinations() {
        List<String> destinations = new ArrayList<>();
        String query = "SELECT DISTINCT destination FROM buses ORDER BY destination";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                destinations.add(rs.getString("destination"));
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting destinations: " + e.getMessage());
        }
        return destinations;
    }
}
