<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.webshop.model.user.UserDTO" %>


<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Manage Users</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gray-100">

    <nav class="flex justify-between items-center p-4 bg-white shadow-md">

        <div class="flex space-x-4">
            <a href="../items?" class="text-blue-600 font-bold">
                Home
            </a>

            <a href="manageUsers?" class="text-blue-600 font-bold">
                Manage Users
            </a>

            <a href="${pageContext.request.contextPath}/staff/deleteOrder" class="text-blue-600 font-bold">
                Manage Orders
            </a>


        </div>

        <div class="flex space-x-4 items-center">

            <a href="${pageContext.request.contextPath}/cart.jsp" class="relative">
                <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor" class="size-6">
                    <path stroke-linecap="round" stroke-linejoin="round" d="M2.25 3h1.386c.51 0 .955.343 1.087.835l.383 1.437M7.5 14.25a3 3 0 0 0-3 3h15.75m-12.75-3h11.218c1.121-2.3 2.1-4.684 2.924-7.138a60.114 60.114 0 0 0-16.536-1.84M7.5 14.25 5.106 5.272M6 20.25a.75.75 0 1 1-1.5 0 .75.75 0 0 1 1.5 0Zm12.75 0a.75.75 0 1 1-1.5 0 .75.75 0 0 1 1.5 0Z" />
                </svg>
            </a>


            <a href="#" class="bg-red-500 hover:bg-red-700 text-white font-bold py-2 px-4 rounded"
               onclick="if (confirm('Are you sure you want to logout?')) { window.location.href = '${pageContext.request.contextPath}/logout'; } return false;">
                Logout
            </a>
        </div>
    </nav>

    <div class="container mx-auto py-12">
        <h1 class="text-4xl font-bold text-center text-blue-600 mb-8">Manage Users</h1>

        <div class="flex justify-center">
            <table class="table-auto w-full max-w-4xl bg-white shadow-md rounded-lg">
                <thead>
                <tr class="bg-blue-600 text-white">
                    <th class="px-4 py-2">User ID</th>
                    <th class="px-4 py-2">Username</th>
                    <th class="px-4 py-2">Role</th>
                    <th class="px-4 py-2">Actions</th>
                </tr>
                </thead>
                <tbody>
                <%
                    List<UserDTO> users = (List< UserDTO >) request.getAttribute("users");
                    if (users != null && !users.isEmpty()) {
                        for (UserDTO user : users) {
                %>
                <tr class="text-center border-b">
                    <td class="px-4 py-2"><%= user.getId() %></td>
                    <td class="px-4 py-2"><%= user.getUsername() %></td>
                    <td class="px-4 py-2"><%= user.getUserRole() %></td>
                    <td class="px-4 py-2">
                        <div class="flex space-x-2 justify-center">
                            <a href="${pageContext.request.contextPath}/adminEditUserRole.jsp?username=<%= user.getUsername() %>"
                               class="bg-blue-500 hover:bg-blue-700 text-white font-bold py-2 px-4 rounded">
                                Edit Role
                            </a>

                            <form action="deleteUser" method="post" onsubmit="return confirm('Are you sure you want to delete this user?');">
                                <input type="hidden" name="username" value="<%= user.getUsername() %>">
                                <button type="submit" class="bg-red-500 hover:bg-red-700 text-white font-bold py-2 px-4 rounded">
                                    Delete
                                </button>
                            </form>
                        </div>
                    </td>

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
