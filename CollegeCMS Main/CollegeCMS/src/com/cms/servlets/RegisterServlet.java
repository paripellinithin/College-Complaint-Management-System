package com.cms.servlets;

import com.cms.dao.UserDao;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String name = request.getParameter("name");
        String rollno = request.getParameter("rollno");
        String branch = request.getParameter("branch_section");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String securityAnswer = request.getParameter("security_answer");

        UserDao dao = new UserDao();
        try {
            boolean isRegistered = dao.registerStudent(name, rollno, branch, email, password, securityAnswer);
            if (isRegistered) {
                request.setAttribute("successMessage", "Registration successful! Please login.");
                RequestDispatcher rd = request.getRequestDispatcher("login.jsp");
                rd.forward(request, response);
            } else {
                request.setAttribute("errorMessage", "Registration failed. Email or Roll No may already exist.");
                RequestDispatcher rd = request.getRequestDispatcher("register.jsp");
                rd.forward(request, response);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Database error: " + e.getMessage());
            RequestDispatcher rd = request.getRequestDispatcher("register.jsp");
            rd.forward(request, response);
        }
    }
}