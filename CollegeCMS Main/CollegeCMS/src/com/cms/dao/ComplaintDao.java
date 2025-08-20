package com.cms.dao;

import com.cms.beans.Complaint;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class ComplaintDao {

    public boolean fileComplaint(int userId, String category, String title, String description) throws SQLException {
        Connection con = DbConnection.getConnection();
        String sql = "INSERT INTO complaints (user_id, category, title, description) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, userId);
        ps.setString(2, category);
        ps.setString(3, title);
        ps.setString(4, description);
        int rowsAffected = ps.executeUpdate();
        con.close();
        return rowsAffected > 0;
    }

    public List<Complaint> getComplaintsByUserId(int userId) throws SQLException {
        List<Complaint> complaints = new ArrayList<>();
        Connection con = DbConnection.getConnection();
        String sql = "SELECT * FROM complaints WHERE user_id = ? ORDER BY complaint_date DESC";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, userId);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Complaint c = new Complaint();
            c.setId(rs.getInt("id"));
            c.setCategory(rs.getString("category"));
            c.setTitle(rs.getString("title"));
            c.setDescription(rs.getString("description"));
            c.setStatus(rs.getString("status"));
            c.setRemarks(rs.getString("remarks"));
            c.setComplaintDate(rs.getTimestamp("complaint_date"));
            complaints.add(c);
        }
        con.close();
        return complaints;
    }

    public List<Complaint> getAllComplaints() throws SQLException {
        List<Complaint> complaints = new ArrayList<>();
        Connection con = DbConnection.getConnection();
        String sql = "SELECT c.*, u.name as user_name FROM complaints c JOIN users u ON c.user_id = u.id ORDER BY c.complaint_date DESC";
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next()) {
            Complaint c = new Complaint();
            c.setId(rs.getInt("id"));
            c.setUserName(rs.getString("user_name"));
            c.setCategory(rs.getString("category"));
            c.setTitle(rs.getString("title"));
            c.setDescription(rs.getString("description"));
            c.setStatus(rs.getString("status"));
            c.setRemarks(rs.getString("remarks"));
            c.setComplaintDate(rs.getTimestamp("complaint_date"));
            complaints.add(c);
        }
        con.close();
        return complaints;
    }

    public boolean updateComplaintStatus(int complaintId, String status, String remarks) throws SQLException {
        Connection con = DbConnection.getConnection();
        String sql = "UPDATE complaints SET status = ?, remarks = ? WHERE id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, status);
        ps.setString(2, remarks);
        ps.setInt(3, complaintId);
        int rowsAffected = ps.executeUpdate();
        con.close();
        return rowsAffected > 0;
    }

    public Map<String, Integer> getComplaintAnalytics() throws SQLException {
        Map<String, Integer> analytics = new HashMap<>();
        Connection con = DbConnection.getConnection();
        String sql = "SELECT status, COUNT(*) as count FROM complaints GROUP BY status";
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        int total = 0;
        while(rs.next()){
            String status = rs.getString("status");
            int count = rs.getInt("count");
            analytics.put(status, count);
            total += count;
        }
        analytics.put("Total", total);
        con.close();
        return analytics;
    }
}