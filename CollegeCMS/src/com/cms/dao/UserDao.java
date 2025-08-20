package com.cms.dao;

import com.cms.beans.User;
import java.sql.*;

public class UserDao {

    public User checkLogin(String email, String password) throws SQLException {
        Connection con = DbConnection.getConnection();
        String sql = "SELECT * FROM users WHERE email = ? AND password = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, email);
        ps.setString(2, password);
        ResultSet rs = ps.executeQuery();
        User user = null;
        if (rs.next()) {
            user = new User();
            user.setId(rs.getInt("id"));
            user.setName(rs.getString("name"));
            user.setEmail(rs.getString("email"));
            user.setRole(rs.getString("role"));
        }
        con.close();
        return user;
    }

    public boolean registerStudent(String name, String rollno, String branch, String email, String password, String securityAnswer) throws SQLException {
        Connection con = DbConnection.getConnection();
        String sql = "INSERT INTO users (name, rollno, branch_section, email, password, security_answer, role) VALUES (?, ?, ?, ?, ?, ?, 'student')";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, name);
        ps.setString(2, rollno);
        ps.setString(3, branch);
        ps.setString(4, email);
        ps.setString(5, password);
        ps.setString(6, securityAnswer);
        int rowsAffected = ps.executeUpdate();
        con.close();
        return rowsAffected > 0;
    }
    
    public boolean updatePassword(String email, String securityAnswer, String newPassword) throws SQLException {
        Connection con = DbConnection.getConnection();
        String sql = "UPDATE users SET password = ? WHERE email = ? AND security_answer = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, newPassword);
        ps.setString(2, email);
        ps.setString(3, securityAnswer);
        int rowsAffected = ps.executeUpdate();
        con.close();
        return rowsAffected > 0;
    }
}