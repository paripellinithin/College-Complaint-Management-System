<%@ page import="com.cms.beans.User" %>
<%@ page import="com.cms.dao.ComplaintDao" %>
<%@ page import="com.cms.beans.Complaint" %>
<%@ page import="java.util.*" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null || !"admin".equals(user.getRole())) {
        response.sendRedirect("login.jsp");
        return;
    }
    ComplaintDao dao = new ComplaintDao();
    List<Complaint> complaints = dao.getAllComplaints();
    Map<String, Integer> analytics = dao.getComplaintAnalytics();
%>
<html>
<head>
    <title>Admin Dashboard</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <nav>
        <h1>Admin Dashboard</h1>
        <a href="logout">Logout</a>
    </nav>
    <div class="container">
        <h2>Complaint Analytics</h2>
        <div class="analytics-box">
            <div class="stat-card"><h3>Total</h3><p><%= analytics.getOrDefault("Total", 0) %></p></div>
            <div class="stat-card"><h3>Pending</h3><p><%= analytics.getOrDefault("Pending", 0) %></p></div>
            <div class="stat-card"><h3>In Progress</h3><p><%= analytics.getOrDefault("In Progress", 0) %></p></div>
            <div class="stat-card"><h3>Resolved</h3><p><%= analytics.getOrDefault("Resolved", 0) %></p></div>
        </div>

        <h2>Manage Complaints</h2>
        <div class="table-container">
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Student</th>
                        <th>Category</th>
                        <th>Title</th>
                        <th>Description</th>
                        <th>Status</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                    <% for(Complaint c : complaints) { %>
                        <tr>
                            <td><%= c.getId() %></td>
                            <td><%= c.getUserName() %></td>
                            <td><%= c.getCategory() %></td>
                            <td><%= c.getTitle() %></td>
                            <td><%= c.getDescription() %></td>
                            <td class="status-<%= c.getStatus().replace(" ", "") %>"><%= c.getStatus() %></td>
                            <td>
                                <form action="updateStatus" method="post">
                                    <input type="hidden" name="complaintId" value="<%= c.getId() %>">
                                    <select name="status">
                                        <option value="Pending" <%= "Pending".equals(c.getStatus()) ? "selected" : "" %>>Pending</option>
                                        <option value="In Progress" <%= "In Progress".equals(c.getStatus()) ? "selected" : "" %>>In Progress</option>
                                        <option value="Resolved" <%= "Resolved".equals(c.getStatus()) ? "selected" : "" %>>Resolved</option>
                                    </select>
                                    <textarea name="remarks" placeholder="Add remarks..."><%= c.getRemarks() != null ? c.getRemarks() : "" %></textarea>
                                    <button type="submit" style="width: auto; padding: 5px 10px; font-size: 0.9rem; margin-top: 5px;">Update</button>
                                </form>
                            </td>
                        </tr>
                    <% } %>
                </tbody>
            </table>
        </div>
    </div>
</body>
</html>