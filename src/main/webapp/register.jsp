<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Register</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="flex items-center justify-center min-h-screen bg-gray-100">

<div class="w-full max-w-md bg-white p-8 rounded-lg shadow-lg">
    <h2 class="text-2xl font-bold text-center text-green-600">Create Your Account</h2>
    <form action="register" method="post" class="mt-8 space-y-6">
        <div>
            <label for="username" class="block text-sm font-medium text-gray-700">Username</label>
            <input type="text" id="username" name="username"
                   class="mt-1 block w-full px-3 py-2 border border-gray-300 rounded-md shadow-sm focus:outline-none focus:ring-green-500 focus:border-green-500 sm:text-sm"
                   required>
        </div>

        <div>
            <label for="password" class="block text-sm font-medium text-gray-700">Password</label>
            <input type="password" id="password" name="password"
                   class="mt-1 block w-full px-3 py-2 border border-gray-300 rounded-md shadow-sm focus:outline-none focus:ring-green-500 focus:border-green-500 sm:text-sm"
                   required>
        </div>

        <div>
            <button type="submit"
                    class="w-full bg-green-600 text-white py-2 px-4 rounded-md hover:bg-green-700 transition-colors">
                Register
            </button>
        </div>
    </form>

    <!-- Error and success message display -->
    <%
        String errorParam = request.getParameter("error");
        String successParam = request.getParameter("success");

        if ("1".equals(errorParam)) {
    %>
    <p class="mt-4 text-red-500 text-center">An error occurred. Please try again.</p>
    <%
    } else if ("2".equals(errorParam)) {
    %>
    <p class="mt-4 text-red-500 text-center">Username is already taken. Please choose another one.</p>
    <%
    } else if ("1".equals(successParam)) {
    %>
    <p class="mt-4 text-green-500 text-center">Account created successfully!</p>
    <a href="items?" class="text-blue-600 font-bold">
        View all items
    </a>
    <%
        }
    %>
    
</div>

</body>
</html>
