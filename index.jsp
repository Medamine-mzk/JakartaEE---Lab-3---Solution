<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Index Page</title>
</head>
<body>
<% if (request.getParameter("message") != null) { %>
        <p style="color: green;"><%= request.getParameter("message") %></p>
<% } %>
<h2>Welcome to Session Demo</h2>
<ul>
    <!-- Hyperlink to login.jsp -->
    <li><a href="login.jsp">Connect to Login</a></li>
    <!-- Hyperlink to InfoServlet -->
    <li><a href="detail">Info Session</a></li>
</ul>
</body>
</html>
