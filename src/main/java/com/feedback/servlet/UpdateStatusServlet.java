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
 * Servlet for updating feedback status
 */
@WebServlet("/UpdateStatusServlet")
public class UpdateStatusServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private FeedbackDAO feedbackDAO;
    
    public void init() {
        feedbackDAO = new FeedbackDAO();
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Check if admin is logged in
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("admin") == null) {
            response.sendRedirect("adminLogin.jsp");
            return;
        }
        
        // Get parameters
        String idStr = request.getParameter("id");
        String status = request.getParameter("status");
        
        // Validate inputs
        if (idStr == null || status == null || status.trim().isEmpty()) {
            response.sendRedirect("adminPanel.jsp?error=Invalid parameters");
            return;
        }
        
        try {
            int id = Integer.parseInt(idStr);
            
            // Update status
            boolean success = feedbackDAO.updateStatus(id, status);
            
            if (success) {
                response.sendRedirect("adminPanel.jsp?message=Status updated successfully");
            } else {
                response.sendRedirect("adminPanel.jsp?error=Failed to update status");
            }
            
        } catch (NumberFormatException e) {
            response.sendRedirect("adminPanel.jsp?error=Invalid ID format");
        }
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doPost(request, response);
    }
}