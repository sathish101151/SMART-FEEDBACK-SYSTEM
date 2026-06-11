package com.feedback.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.feedback.dao.FeedbackDAO;
import com.feedback.model.Feedback;

/**
 * Servlet for adding new feedback
 */
@WebServlet("/AddFeedbackServlet")
public class AddFeedbackServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private FeedbackDAO feedbackDAO;
    
    public void init() {
        feedbackDAO = new FeedbackDAO();
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Get form parameters
        String name = request.getParameter("name");
        String department = request.getParameter("department");
        String category = request.getParameter("category");
        String feedbackText = request.getParameter("feedback");
        
        // Validate inputs
        if (name == null || name.trim().isEmpty() ||
            department == null || department.trim().isEmpty() ||
            category == null || category.trim().isEmpty() ||
            feedbackText == null || feedbackText.trim().isEmpty()) {
            
            request.setAttribute("error", "All fields are required!");
            request.getRequestDispatcher("index.jsp").forward(request, response);
            return;
        }
        
        // Create Feedback object
        Feedback feedback = new Feedback(name, department, category, feedbackText);
        
        // Add to database
        boolean success = feedbackDAO.addFeedback(feedback);
        
        if (success) {
            request.setAttribute("message", "Feedback submitted successfully!");
            request.getRequestDispatcher("index.jsp").forward(request, response);
        } else {
            request.setAttribute("error", "Failed to submit feedback. Please try again.");
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.sendRedirect("index.jsp");
    }
}