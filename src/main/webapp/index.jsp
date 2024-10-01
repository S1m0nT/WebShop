<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Hello World JSP</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="flex items-center justify-center min-h-screen bg-gray-100">
    <div class="text-center bg-white p-8 rounded-lg shadow-lg">
        <h1 class="text-3xl font-bold text-blue-600">Hello, World!</h1>
        <p class="mt-4 text-gray-700">This is a simple JSP page to test the server.</p>
        <p class="mt-2 text-gray-600">Current Date and Time: <%= new java.util.Date() %></p>
        <a href="viewItems.jsp" class="mt-4 inline-block px-4 py-2 text-white bg-blue-600 rounded hover:bg-blue-700">
            View Items
        </a>
    </div>
</body>
</html>
