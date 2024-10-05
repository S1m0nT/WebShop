<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit User Role</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gray-100">
<div class="container mx-auto py-12">
    <h1 class="text-4xl font-bold text-center text-blue-600 mb-8">Edit User Role</h1>

    <form action="${pageContext.request.contextPath}/admin/updateUserRole" method="post" class="bg-white p-6 rounded-lg shadow-md">

        <input type="hidden" name="username" value="<%= request.getParameter("username") %>">
        <p class="mb-4 text-gray-700"><strong>Username:</strong> <%= request.getParameter("username") %></p>

        <div class="mb-4">
            <label for="role" class="block text-gray-700 font-bold mb-2">Select New Role:</label>
            <select id="role" name="role" class="w-full px-4 py-2 border rounded-lg">
                <option value="ADMIN">ADMIN</option>
                <option value="STOREMAN">STOREMAN</option>
                <option value="CUSTOMER">CUSTOMER</option>
            </select>
        </div>

        <button type="submit" class="bg-blue-500 hover:bg-blue-700 text-white font-bold py-2 px-4 rounded">
            Update Role
        </button>
    </form>
</div>
</body>
</html>
