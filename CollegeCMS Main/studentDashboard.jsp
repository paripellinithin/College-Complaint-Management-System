<%@ page import="com.cms.beans.User" %>
<%@ page import="com.cms.dao.ComplaintDao" %>
<%@ page import="com.cms.beans.Complaint" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null || !"student".equals(user.getRole())) {
        response.sendRedirect("login.jsp");
        return;
    }
    ComplaintDao dao = new ComplaintDao();
    List<Complaint> complaints = dao.getComplaintsByUserId(user.getId());
%>
<html>
<head>
    <title>Student Dashboard</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <nav>
        <h1>Welcome, <%= user.getName() %></h1>
        <a href="logout">Logout</a>
    </nav>
    <div class="container">
        <h2>Your Dashboard</h2>
         <%
            String message = (String) session.getAttribute("message");
            if (message != null) {
        %>
            <p class="message success"><%= message %></p>
        <%
                session.removeAttribute("message");
            }
        %>
        <a href="complaintForm.jsp" style="text-decoration:none;"><button style="width:auto; padding: 0.8rem 1.5rem; margin-bottom: 1.5rem;">File a New Complaint</button></a>

        <h3>Your Complaint History</h3>
        <div class="table-container">
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Category</th>
                        <th>Title</th>
                        <th>Status</th>
                        <th>Remarks from Admin</th>
                        <th>Date</th>
                    </tr>
                </thead>
                <tbody>
                    <% if(complaints.isEmpty()) { %>
                        <tr><td colspan="6">You have not filed any complaints yet.</td></tr>
                    <% } else {
                        for(Complaint c : complaints) { %>
                            <tr>
                                <td><%= c.getId() %></td>
                                <td><%= c.getCategory() %></td>
                                <td><%= c.getTitle() %></td>
                                <td class="status-<%= c.getStatus().replace(" ", "") %>"><%= c.getStatus() %></td>
                                <td><%= c.getRemarks() != null ? c.getRemarks() : "No remarks yet." %></td>
                                <td><%= new java.text.SimpleDateFormat("dd MMM yyyy, hh:mm a").format(c.getComplaintDate()) %></td>
                            </tr>
                        <% }
                    } %>
                </tbody>
            </table>
        </div>
    </div>
</body>
</html>