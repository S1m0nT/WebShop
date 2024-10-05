<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Access Denied</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="flex items-center justify-center min-h-screen bg-gray-100">
    <div class="w-full max-w-md bg-white p-8 rounded-lg shadow-lg text-center">
        <h1 class="text-2xl font-bold text-red-600">Item cannot be added to cart.</h1>
        <p class="mt-4 text-gray-700">There are no items left in stock</p>
        <a href="items?" class="mt-6 inline-block px-4 py-2 text-white bg-blue-600 rounded hover:bg-blue-700 transition-colors">
            Return
        </a>
    </div>
</body>
</html>
