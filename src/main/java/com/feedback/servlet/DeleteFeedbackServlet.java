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
 * Servlet for deleting feedback
 */
@WebServlet("/DeleteFeedbackServlet")
public class DeleteFeedbackServlet extends HttpServlet {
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
        
        // Get feedback ID
        String idStr = request.getParameter("id");
        
        // Validate input
        if (idStr == null || idStr.trim().isEmpty()) {
            response.sendRedirect("adminPanel.jsp?error=Invalid ID");
            return;
        }
        
        try {
            int id = Integer.parseInt(idStr);
            
            // Delete feedback
            boolean success = feedbackDAO.deleteFeedback(id);
            
            if (success) {
                response.sendRedirect("adminPanel.jsp?message=Feedback deleted successfully");
            } else {
                response.sendRedirect("adminPanel.jsp?error=Failed to delete feedback");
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