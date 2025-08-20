package com.cms.servlets;

import com.cms.dao.ComplaintDao;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

public class UpdateStatusServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int complaintId = Integer.parseInt(request.getParameter("complaintId"));
        String status = request.getParameter("status");
        String remarks = request.getParameter("remarks");

        ComplaintDao dao = new ComplaintDao();
        try {
            dao.updateComplaintStatus(complaintId, status, remarks);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        response.sendRedirect("adminDashboard.jsp");
    }
}