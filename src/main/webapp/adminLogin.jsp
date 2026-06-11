<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Login - Smart Feedback System</title>
    <link rel="stylesheet" href="css/style.css">
    <style>
        .login-container {
            max-width: 450px;
            margin: 50px auto;
        }
        
        .login-icon {
            text-align: center;
            font-size: 4em;
            margin-bottom: 20px;
            color: #667eea;
        }
    </style>
</head>
<body>
    <div class="container login-container">
        <div class="login-icon">🔐</div>
        <h1>Admin Login</h1>
        <p class="subtitle">Access the Admin Panel</p>
        
        <!-- Navigation Links -->
        <div class="nav-links">
            <a href="index.jsp">Submit Feedback</a>
            <a href="viewFeedback.jsp">View Feedback</a>
        </div>
        
        <!-- Error Message -->
        <% 
            String error = (String) request.getAttribute("error");
            if (error != null) {
        %>
            <div class="error"><%= error %></div>
        <% 
            }
        %>
        
        <!-- Login Form -->
        <form action="AdminLoginServlet" method="post">
            <div class="form-group">
                <label for="username">Username: *</label>
                <input type="text" id="username" name="username" placeholder="Enter admin username" required autofocus>
            </div>
            
            <div class="form-group">
                <label for="password">Password: *</label>
                <input type="password" id="password" name="password" placeholder="Enter password" required>
            </div>
            
            <button type="submit" class="btn btn-submit">Login</button>
        </form>
        
        <div class="text-center mt-20">
            <p style="color: #999; font-size: 0.9em;">
                Default Credentials:<br>
                <strong>Username:</strong> admin | <strong>Password:</strong> admin123
            </p>
        </div>
    </div>
</body>
</html>
