<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Submit Feedback - Smart Feedback System</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="container">
        <h1>Smart Feedback System</h1>
        <p class="subtitle">Submit Your Feedback, Complaints, or Suggestions</p>
        
        <!-- Navigation Links -->
        <div class="nav-links">
            <a href="index.jsp">Submit Feedback</a>
            <a href="viewFeedback.jsp">View All Feedback</a>
            <a href="adminLogin.jsp">Admin Login</a>
        </div>
        
        <!-- Success/Error Messages -->
        <% 
            String message = (String) request.getAttribute("message");
            String error = (String) request.getAttribute("error");
            
            if (message != null) {
        %>
            <div class="message"><%= message %></div>
        <% 
            }
            if (error != null) {
        %>
            <div class="error"><%= error %></div>
        <% 
            }
        %>
        
        <h2>Submit New Feedback</h2>
        
        <!-- Feedback Form -->
        <form action="AddFeedbackServlet" method="post">
            <div class="form-group">
                <label for="name">Your Name: *</label>
                <input type="text" id="name" name="name" placeholder="Enter your full name" required>
            </div>
            
            <div class="form-group">
                <label for="department">Department: *</label>
                <input type="text" id="department" name="department" placeholder="e.g., IT, HR, Sales" required>
            </div>
            
            <div class="form-group">
                <label for="category">Category: *</label>
                <select id="category" name="category" required>
                    <option value="">-- Select Category --</option>
                    <option value="Technical">Technical Issue</option>
                    <option value="HR">HR Related</option>
                    <option value="Facilities">Facilities</option>
                    <option value="Suggestion">Suggestion</option>
                    <option value="Complaint">Complaint</option>
                    <option value="Other">Other</option>
                </select>
            </div>
            
            <div class="form-group">
                <label for="feedback">Feedback/Issue: *</label>
                <textarea id="feedback" name="feedback" placeholder="Describe your feedback, issue, or suggestion in detail..." required></textarea>
            </div>
            
            <button type="submit" class="btn btn-submit">Submit Feedback</button>
        </form>
        
        <div class="text-center mt-20">
            <p style="color: #666; font-size: 0.9em;">
                All submitted feedback will be reviewed by the admin team.
            </p>
        </div>
    </div>
</body>
</html>
