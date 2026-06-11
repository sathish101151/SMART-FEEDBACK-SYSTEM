package com.feedback.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.feedback.dao.FeedbackDAO;

/**
 * Servlet for admin login
 */
@WebServlet("/AdminLoginServlet")
public class AdminLoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private FeedbackDAO feedbackDAO;
    
    public void init() {
        feedbackDAO = new FeedbackDAO();
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Get login credentials
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        // Validate inputs
        if (username == null || username.trim().isEmpty() ||
            password == null || password.trim().isEmpty()) {
            
            request.setAttribute("error", "Username and password are required!");
            request.getRequestDispatcher("adminLogin.jsp").forward(request, response);
            return;
        }
        
        // Verify credentials
        boolean isValid = feedbackDAO.verifyAdmin(username, password);
        
        if (isValid) {
            // Create session
            HttpSession session = request.getSession();
            session.setAttribute("admin", username);
            session.setMaxInactiveInterval(30 * 60); // 30 minutes
            
            // Redirect to admin panel
            response.sendRedirect("adminPanel.jsp");
        } else {
            request.setAttribute("error", "Invalid username or password!");
            request.getRequestDispatcher("adminLogin.jsp").forward(request, response);
        }
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Logout functionality
        String action = request.getParameter("action");
        
        if ("logout".equals(action)) {
            HttpSession session = request.getSession(false);
            if (session != null) {
                session.invalidate();
            }
            response.sendRedirect("adminLogin.jsp");
        } else {
            response.sendRedirect("adminLogin.jsp");
        }
    }
}