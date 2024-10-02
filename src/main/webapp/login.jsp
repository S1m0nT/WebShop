<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Login</title>
</head>
<body>
<h2>Login to Webshop</h2>

<!-- Simple login form -->
<form action="login" method="post">
    <label for="username">Username:</label>
    <input type="text" id="username" name="username" required><br><br>

    <label for="password">Password:</label>
    <input type="password" id="password" name="password" required><br><br>

    <button type="submit">Login</button>
</form>

<!-- Display an error message if login fails -->
<c:if test="${param.error == '1'}">
    <p style="color:red;">Invalid username or password. Please try again.</p>
</c:if>
</body>
</html>
