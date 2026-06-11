package com.feedback.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.feedback.dao.FeedbackDAO;
import com.feedback.model.Feedback;

/**
 * Servlet for viewing all feedback
 */
@WebServlet("/ViewFeedbackServlet")
public class ViewFeedbackServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private FeedbackDAO feedbackDAO;
    
    public void init() {
        feedbackDAO = new FeedbackDAO();
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Get all feedback from database
        List<Feedback> feedbackList = feedbackDAO.getAllFeedback();
        
        // Set as request attribute
        request.setAttribute("feedbackList", feedbackList);
        
        // Forward to JSP
        request.getRequestDispatcher("viewFeedback.jsp").forward(request, response);
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}