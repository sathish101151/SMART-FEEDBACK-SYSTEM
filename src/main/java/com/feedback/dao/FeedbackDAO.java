package com.feedback.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.feedback.model.Feedback;
import com.feedback.util.DBConnection;

/**
 * Data Access Object for Feedback
 * Handles all database operations (CRUD)
 */
public class FeedbackDAO {
    
    /**
     * Add new feedback to database
     * @param feedback Feedback object
     * @return true if successful, false otherwise
     */
    public boolean addFeedback(Feedback feedback) {
        String query = "INSERT INTO feedback (name, department, category, feedback_text, status) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, feedback.getName());
            pstmt.setString(2, feedback.getDepartment());
            pstmt.setString(3, feedback.getCategory());
            pstmt.setString(4, feedback.getFeedbackText());
            pstmt.setString(5, "Pending"); // Default status
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error adding feedback!");
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Get all feedback from database
     * @return List of all feedback entries
     */
    public List<Feedback> getAllFeedback() {
        List<Feedback> feedbackList = new ArrayList<>();
        String query = "SELECT * FROM feedback ORDER BY submission_date DESC";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                Feedback feedback = new Feedback(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("department"),
                    rs.getString("category"),
                    rs.getString("feedback_text"),
                    rs.getString("status"),
                    rs.getTimestamp("submission_date")
                );
                feedbackList.add(feedback);
            }
            
        } catch (SQLException e) {
            System.err.println("Error retrieving feedback!");
            e.printStackTrace();
        }
        
        return feedbackList;
    }
    
    /**
     * Get feedback by ID
     * @param id Feedback ID
     * @return Feedback object or null
     */
    public Feedback getFeedbackById(int id) {
        String query = "SELECT * FROM feedback WHERE id = ?";
        Feedback feedback = null;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                feedback = new Feedback(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("department"),
                    rs.getString("category"),
                    rs.getString("feedback_text"),
                    rs.getString("status"),
                    rs.getTimestamp("submission_date")
                );
            }
            
            rs.close();
            
        } catch (SQLException e) {
            System.err.println("Error retrieving feedback by ID!");
            e.printStackTrace();
        }
        
        return feedback;
    }
    
    /**
     * Update feedback status
     * @param id Feedback ID
     * @param status New status
     * @return true if successful, false otherwise
     */
    public boolean updateStatus(int id, String status) {
        String query = "UPDATE feedback SET status = ? WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, status);
            pstmt.setInt(2, id);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating feedback status!");
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Delete feedback by ID
     * @param id Feedback ID
     * @return true if successful, false otherwise
     */
    public boolean deleteFeedback(int id) {
        String query = "DELETE FROM feedback WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, id);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error deleting feedback!");
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Verify admin credentials
     * @param username Admin username
     * @param password Admin password
     * @return true if valid, false otherwise
     */
    public boolean verifyAdmin(String username, String password) {
        String query = "SELECT * FROM admin WHERE username = ? AND password = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            
            ResultSet rs = pstmt.executeQuery();
            boolean isValid = rs.next();
            rs.close();
            
            return isValid;
            
        } catch (SQLException e) {
            System.err.println("Error verifying admin credentials!");
            e.printStackTrace();
            return false;
        }
    }
}