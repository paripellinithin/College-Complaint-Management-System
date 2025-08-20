package com.cms.servlets;

import com.cms.dao.UserDao;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

public class ForgotPasswordServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        String securityAnswer = request.getParameter("security_answer");
        String newPassword = request.getParameter("new_password");

        UserDao dao = new UserDao();
        try {
            boolean isUpdated = dao.updatePassword(email, securityAnswer, newPassword);
            if (isUpdated) {
                request.setAttribute("successMessage", "Password has been reset successfully. Please login.");
                RequestDispatcher rd = request.getRequestDispatcher("login.jsp");
                rd.forward(request, response);
            } else {
                request.setAttribute("errorMessage", "Invalid email or security answer.");
                RequestDispatcher rd = request.getRequestDispatcher("forgotPassword.jsp");
                rd.forward(request, response);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Database error: " + e.getMessage());
            RequestDispatcher rd = request.getRequestDispatcher("forgotPassword.jsp");
            rd.forward(request, response);
        }
    }
}