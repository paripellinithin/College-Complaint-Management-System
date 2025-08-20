<%@ page import="com.cms.beans.User" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null||!"student".equals(user.getRole())) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<html>
<head>
    <title>File a Complaint</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <nav>
        <h1>File a Complaint</h1>
        <div>
            <a href="studentDashboard.jsp">Dashboard</a>
            <a href="logout">Logout</a>
        </div>
    </nav>
    <div class="container form-container">
        <h2>New Complaint Form</h2>
        <form action="submitComplaint" method="post">
            <label for="category">Complaint Category:</label>
            <select id="category" name="category" required>
                <option value="">-- Select Category --</option>
                <option value="CSE Block">CSE Block</option>
                <option value="IT Block">IT Block</option>
                <option value="Hostel">Hostel</option>
                <option value="Mess">Mess/Canteen</option>
                <option value="Academics">Academics</option>
                <option value="Other">Other</option>
            </select>

            <label for="title">Complaint Title:</label>
            <input type="text" id="title" name="title" required>

            <label for="description">Detailed Description:</label>
            <textarea id="description" name="description" required></textarea>

            <button type="submit">Submit Complaint</button>
        </form>
    </div>
</body>
</html>