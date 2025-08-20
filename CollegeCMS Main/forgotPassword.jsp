<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Forgot Password</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="container form-container">
        <h2>Reset Password</h2>
        <% if (request.getAttribute("errorMessage") != null) { %>
            <p class="message error"><%= request.getAttribute("errorMessage") %></p>
        <% } %>
        <form action="forgotPassword" method="post">
            <label for="email">Your Email:</label>
            <input type="email" id="email" name="email" required>

            <label for="security_answer">Security Question: What is your favourite animal?</label>
            <input type="text" id="security_answer" name="security_answer" required>
            
            <label for="new_password">New Password:</label>
            <input type="password" id="new_password" name="new_password" required>

            <button type="submit">Reset Password</button>
        </form>
         <p style="text-align: center; margin-top: 1rem;"><a href="login.jsp">Back to Login</a></p>
    </div>
</body>
</html>