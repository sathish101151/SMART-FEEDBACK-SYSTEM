package com.feedback.model;

import java.sql.Timestamp;

/**
 * Feedback Model Class
 * Represents a feedback entry
 */
public class Feedback {
    
    private int id;
    private String name;
    private String department;
    private String category;
    private String feedbackText;
    private String status;
    private Timestamp submissionDate;
    
    // Default Constructor
    public Feedback() {
    }
    
    // Parameterized Constructor
    public Feedback(String name, String department, String category, String feedbackText) {
        this.name = name;
        this.department = department;
        this.category = category;
        this.feedbackText = feedbackText;
        this.status = "Pending"; // Default status
    }
    
    // Constructor with all fields
    public Feedback(int id, String name, String department, String category, 
                   String feedbackText, String status, Timestamp submissionDate) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.category = category;
        this.feedbackText = feedbackText;
        this.status = status;
        this.submissionDate = submissionDate;
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDepartment() {
        return department;
    }
    
    public void setDepartment(String department) {
        this.department = department;
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    
    public String getFeedbackText() {
        return feedbackText;
    }
    
    public void setFeedbackText(String feedbackText) {
        this.feedbackText = feedbackText;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public Timestamp getSubmissionDate() {
        return submissionDate;
    }
    
    public void setSubmissionDate(Timestamp submissionDate) {
        this.submissionDate = submissionDate;
    }
    
    @Override
    public String toString() {
        return "Feedback [id=" + id + ", name=" + name + ", department=" + department + 
               ", category=" + category + ", status=" + status + ", submissionDate=" + submissionDate + "]";
    }
}