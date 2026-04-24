package com.busreservation.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.busreservation.model.User;
import com.busreservation.util.DatabaseConnection;

public class UserDAO {
    
    /**
     * Register a new user
     */
    public static boolean registerUser(User user) {
        String query = "INSERT INTO users (full_name, email, phone, username, password) VALUES (?, ?, ?, ?, ?)";
        
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(query);
            
            pstmt.setString(1, user.getFullName());
            pstmt.setString(2, user.getEmail());
            pstmt.setString(3, user.getPhone());
            pstmt.setString(4, user.getUsername());
            pstmt.setString(5, user.getPassword());
            
            int rowsAffected = pstmt.executeUpdate();
            pstmt.close();
            System.out.println("✓ User registered successfully!");
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Error registering user: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Authenticate user with username and password
     */
    public static User loginUser(String username, String password) {
        String query = "SELECT * FROM users WHERE username = ? AND password = ?";
        
        try {
            Connection conn = DatabaseConnection.getConnection(); 
            if (conn == null) {
                System.err.println("❌ Database connection is null!");
                return null;
            }
            
            System.out.println("DEBUG: Executing login query for username: " + username);
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                User user = new User(
                    rs.getInt("user_id"),
                    rs.getString("full_name"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("username"),
                    rs.getString("password")
                );
                System.out.println("✓ Login successful for: " + username);
                pstmt.close();
                return user;
            } else {
                System.out.println("❌ No user found with username: " + username);
            }
            
            pstmt.close();
            
        } catch (SQLException e) {
            System.err.println("❌ Error during login: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
    
    /**
     * Check if username already exists
     */
    public static boolean usernameExists(String username) {
        String query = "SELECT COUNT(*) FROM users WHERE username = ?";
        
        try {
            Connection conn = DatabaseConnection.getConnection();
            if (conn == null) {
                System.err.println("❌ Database connection is null!");
                return false;
            }
            
            System.out.println("DEBUG: Checking username exists: " + username);
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                int count = rs.getInt(1);
                System.out.println("DEBUG: Username count: " + count);
                pstmt.close();
                return count > 0;
            }
            pstmt.close();
            
        } catch (SQLException e) {
            System.err.println("❌ Error checking username: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
    
    /**
     * Check if email already exists
     */
    public static boolean emailExists(String email) {
        String query = "SELECT COUNT(*) FROM users WHERE email = ?";
        
        try {
            Connection conn = DatabaseConnection.getConnection();
            if (conn == null) {
                System.err.println("❌ Database connection is null!");
                return false;
            }
            
            System.out.println("DEBUG: Checking email exists: " + email);
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                int count = rs.getInt(1);
                System.out.println("DEBUG: Email count: " + count);
                pstmt.close();
                return count > 0;
            }
            pstmt.close();
            
        } catch (SQLException e) {
            System.err.println("❌ Error checking email: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
    
    /**
     * Get user by ID
     */
    public static User getUserById(int userId) {
        String query = "SELECT * FROM users WHERE user_id = ?";
        
        try {
            Connection conn = DatabaseConnection.getConnection();
            if (conn == null) {
                System.err.println("❌ Database connection is null!");
                return null;
            }
            
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                User user = new User(
                    rs.getInt("user_id"),
                    rs.getString("full_name"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("username"),
                    rs.getString("password")
                );
                pstmt.close();
                return user;
            }
            pstmt.close();
            
        } catch (SQLException e) {
            System.err.println("❌ Error getting user: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
}
