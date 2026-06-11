<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.feedback.model.Feedback" %>
<%@ page import="com.feedback.dao.FeedbackDAO" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%
    // Check if admin is logged in
    if (session.getAttribute("admin") == null) {
        response.sendRedirect("adminLogin.jsp");
        return;
    }
    
    String adminName = (String) session.getAttribute("admin");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Panel - Smart Feedback System</title>
    <link rel="stylesheet" href="css/style.css">
    <style>
        .wide-container {
            max-width: 1200px;
        }
        
        .stats {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 20px;
            margin-bottom: 30px;
        }
        
        .stat-card {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 20px;
            border-radius: 10px;
            text-align: center;
        }
        
        .stat-number {
            font-size: 2.5em;
            font-weight: bold;
            margin-bottom: 5px;
        }
        
        .stat-label {
            font-size: 0.9em;
            opacity: 0.9;
        }
    </style>
</head>
<body>
    <div class="container wide-container">
        <!-- Admin Header -->
        <div class="admin-header">
            <div>
                <h1>Admin Panel</h1>
                <p class="welcome-text">Welcome, <%= adminName %>!</p>
            </div>
            <a href="AdminLoginServlet?action=logout" class="btn btn-danger logout-btn">Logout</a>
        </div>
        
        <!-- Messages -->
        <% 
            String message = request.getParameter("message");
            String error = request.getParameter("error");
            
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
        
        <%
            // Get all feedback
            FeedbackDAO feedbackDAO = new FeedbackDAO();
            List<Feedback> feedbackList = feedbackDAO.getAllFeedback();
            SimpleDateFormat dateFormat = new SimpleDateFormat("MMM dd, yyyy hh:mm a");
            
            // Calculate statistics
            int totalFeedback = feedbackList.size();
            int pendingCount = 0;
            int inProgressCount = 0;
            int resolvedCount = 0;
            
            for (Feedback fb : feedbackList) {
                String status = fb.getStatus();
                if ("Pending".equals(status)) pendingCount++;
                else if ("In Progress".equals(status)) inProgressCount++;
                else if ("Resolved".equals(status)) resolvedCount++;
            }
        %>
        
        <!-- Statistics Dashboard -->
        <div class="stats">
            <div class="stat-card">
                <div class="stat-number"><%= totalFeedback %></div>
                <div class="stat-label">Total Feedback</div>
            </div>
            <div class="stat-card" style="background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);">
                <div class="stat-number"><%= pendingCount %></div>
                <div class="stat-label">Pending</div>
            </div>
            <div class="stat-card" style="background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);">
                <div class="stat-number"><%= inProgressCount %></div>
                <div class="stat-label">In Progress</div>
            </div>
            <div class="stat-card" style="background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);">
                <div class="stat-number"><%= resolvedCount %></div>
                <div class="stat-label">Resolved</div>
            </div>
        </div>
        
        <h2>Manage Feedback</h2>
        
        <%
            if (feedbackList != null && !feedbackList.isEmpty()) {
        %>
            <div class="table-container">
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Name</th>
                            <th>Department</th>
                            <th>Category</th>
                            <th>Feedback</th>
                            <th>Status</th>
                            <th>Date</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <%
                            for (Feedback feedback : feedbackList) {
                                String statusClass = "status-pending";
                                if ("In Progress".equals(feedback.getStatus())) {
                                    statusClass = "status-in-progress";
                                } else if ("Resolved".equals(feedback.getStatus())) {
                                    statusClass = "status-resolved";
                                }
                        %>
                            <tr>
                                <td><strong>#<%= feedback.getId() %></strong></td>
                                <td><%= feedback.getName() %></td>
                                <td><%= feedback.getDepartment() %></td>
                                <td><span class="category-badge"><%= feedback.getCategory() %></span></td>
                                <td style="max-width: 300px;">
                                    <%= feedback.getFeedbackText().length() > 100 
                                        ? feedback.getFeedbackText().substring(0, 100) + "..." 
                                        : feedback.getFeedbackText() %>
                                </td>
                                <td>
                                    <span class="status <%= statusClass %>">
                                        <%= feedback.getStatus() %>
                                    </span>
                                </td>
                                <td style="font-size: 0.85em;">
                                    <%= dateFormat.format(feedback.getSubmissionDate()) %>
                                </td>
                                <td>
                                    <div class="action-buttons">
                                        <!-- Update Status Form -->
                                        <form action="UpdateStatusServlet" method="post" style="display: inline;">
                                            <input type="hidden" name="id" value="<%= feedback.getId() %>">
                                            <select name="status" onchange="this.form.submit()" class="btn-small" style="padding: 6px; border: 2px solid #667eea; border-radius: 5px;">
                                                <option value="">Change Status</option>
                                                <option value="Pending" <%= "Pending".equals(feedback.getStatus()) ? "selected" : "" %>>Pending</option>
                                                <option value="In Progress" <%= "In Progress".equals(feedback.getStatus()) ? "selected" : "" %>>In Progress</option>
                                                <option value="Resolved" <%= "Resolved".equals(feedback.getStatus()) ? "selected" : "" %>>Resolved</option>
                                            </select>
                                        </form>
                                        
                                        <!-- Delete Form -->
                                        <form action="DeleteFeedbackServlet" method="post" style="display: inline;" 
                                              onsubmit="return confirm('Are you sure you want to delete this feedback?');">
                                            <input type="hidden" name="id" value="<%= feedback.getId() %>">
                                            <button type="submit" class="btn btn-danger btn-small">Delete</button>
                                        </form>
                                    </div>
                                </td>
                            </tr>
                        <%
                            }
                        %>
                    </tbody>
                </table>
            </div>
        <%
            } else {
        %>
            <div class="empty-state">
                <div style="font-size: 4em; margin-bottom: 20px; opacity: 0.3;">📭</div>
                <p>No feedback available to manage.</p>
            </div>
        <%
            }
        %>
        
        <div class="text-center mt-20">
            <a href="viewFeedback.jsp" class="btn">View User Feedback Page</a>
        </div>
    </div>
</body>
</html>
