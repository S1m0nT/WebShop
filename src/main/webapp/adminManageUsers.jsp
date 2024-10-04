<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.webshop.model.user.User" %>
<%@ page import="java.util.List" %>


<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Manage Users</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gray-100">
<div class="container mx-auto py-12">
    <h1 class="text-4xl font-bold text-center text-blue-600 mb-8">Manage Users</h1>

    <div class="flex justify-center">
        <table class="table-auto w-full max-w-4xl bg-white shadow-md rounded-lg">
            <thead>
            <tr class="bg-blue-600 text-white">
                <th class="px-4 py-2">User ID</th>
                <th class="px-4 py-2">Username</th>
                <th class="px-4 py-2">Role</th>
            </tr>
            </thead>
            <tbody>
            <%
                List<User> users = (List<User>) request.getAttribute("users");
                if (users != null && !users.isEmpty()) {
                    for (User user : users) {
            %>
            <tr class="text-center border-b">
                <td class="px-4 py-2"><%= user.getId() %></td>
                <td class="px-4 py-2"><%= user.getUsername() %></td>
                <td class="px-4 py-2"><%= user.getUserRole() %></td>
            </tr>
            <%
                }
            } else {
            %>
            <tr>
                <td colspan="3" class="px-4 py-2 text-center text-red-500">No users available.</td>
            </tr>
            <%
                }
            %>
            </tbody>
        </table>
    </div>
</div>
</body>
</html>
