package com.cms.servlets;

import com.cms.beans.User;
import com.cms.dao.ComplaintDao;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

public class SubmitComplaintServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String category = request.getParameter("category");
        String title = request.getParameter("title");
        String description = request.getParameter("description");

        ComplaintDao dao = new ComplaintDao();
        try {
            boolean success = dao.fileComplaint(user.getId(), category, title, description);
            if(success) {
                session.setAttribute("message", "Complaint submitted successfully!");
            } else {
                session.setAttribute("message", "Failed to submit complaint.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            session.setAttribute("message", "Database error: " + e.getMessage());
        }
        response.sendRedirect("studentDashboard.jsp");
    }
}