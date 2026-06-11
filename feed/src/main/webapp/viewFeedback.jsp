<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.feedback.model.Feedback" %>
<%@ page import="com.feedback.dao.FeedbackDAO" %>
<%@ page import="java.text.SimpleDateFormat" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>View Feedback - Smart Feedback System</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="container">
        <h1>Smart Feedback System</h1>
        <p class="subtitle">View All Submitted Feedback</p>
        
        <!-- Navigation Links -->
        <div class="nav-links">
            <a href="index.jsp">Submit Feedback</a>
            <a href="viewFeedback.jsp">View All Feedback</a>
            <a href="adminLogin.jsp">Admin Login</a>
        </div>
        
        <h2>All Feedback Entries</h2>
        
        <%
            // Get all feedback from database
            FeedbackDAO feedbackDAO = new FeedbackDAO();
            List<Feedback> feedbackList = feedbackDAO.getAllFeedback();
            SimpleDateFormat dateFormat = new SimpleDateFormat("MMM dd, yyyy hh:mm a");
            
            if (feedbackList != null && !feedbackList.isEmpty()) {
        %>
            <p style="color: #666; margin-bottom: 20px;">
                Total Feedback: <strong><%= feedbackList.size() %></strong>
            </p>
            
            <!-- Feedback Cards -->
            <%
                for (Feedback feedback : feedbackList) {
                    String statusClass = "status-pending";
                    if ("In Progress".equals(feedback.getStatus())) {
                        statusClass = "status-in-progress";
                    } else if ("Resolved".equals(feedback.getStatus())) {
                        statusClass = "status-resolved";
                    }
            %>
                <div class="feedback-card">
                    <div class="feedback-header">
                        <div class="feedback-info">
                            <div class="feedback-name"><%= feedback.getName() %></div>
                            <div class="feedback-meta">
                                <strong>Department:</strong> <%= feedback.getDepartment() %> | 
                                <strong>Submitted:</strong> <%= dateFormat.format(feedback.getSubmissionDate()) %>
                            </div>
                        </div>
                        <span class="status <%= statusClass %>"><%= feedback.getStatus() %></span>
                    </div>
                    
                    <div class="feedback-text">
                        <%= feedback.getFeedbackText() %>
                    </div>
                    
                    <div class="feedback-footer">
                        <span class="category-badge">
                            📁 <%= feedback.getCategory() %>
                        </span>
                        <span style="color: #999; font-size: 0.9em;">
                            ID: #<%= feedback.getId() %>
                        </span>
                    </div>
                </div>
            <%
                }
            %>
        <%
            } else {
        %>
            <div class="empty-state">
                <div style="font-size: 4em; margin-bottom: 20px; opacity: 0.3;">📝</div>
                <p>No feedback submitted yet.</p>
                <a href="index.jsp" class="btn">Submit First Feedback</a>
            </div>
        <%
            }
        %>
        
        <div class="text-center mt-20">
            <a href="index.jsp" class="btn">Submit New Feedback</a>
        </div>
    </div>
</body>
</html>
