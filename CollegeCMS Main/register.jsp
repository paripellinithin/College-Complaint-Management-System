<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Student Registration</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="container form-container">
        <h2>Student Registration</h2>
        <% if (request.getAttribute("errorMessage") != null) { %>
            <p class="message error"><%= request.getAttribute("errorMessage") %></p>
        <% } %>
        <form action="register" method="post">
            <label for="name">Full Name:</label>
            <input type="text" id="name" name="name" required>

            <label for="rollno">Roll Number:</label>
            <input type="text" id="rollno" name="rollno" required>

            <label for="branch_section">Branch & Section:</label>
            <input type="text" id="branch_section" name="branch_section" placeholder="e.g., CSE-A" required>

            <label for="email">Email:</label>
            <input type="email" id="email" name="email" required>

            <label for="password">Password:</label>
            <input type="password" id="password" name="password" required>

            <label for="security_answer">Security Question: What is your favourite animal?</label>
            <input type="text" id="security_answer" name="security_answer" required>

            <button type="submit">Register</button>
        </form>
        <p style="text-align: center; margin-top: 1rem;">Already have an account? <a href="login.jsp">Login here</a></p>
    </div>
</body>
</html>