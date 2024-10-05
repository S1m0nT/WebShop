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
        <h1 class="text-2xl font-bold text-red-600">Order has been placed.</h1>
        <p class="mt-4 text-gray-700">Your receipt has been sent to your mail (not really)</p>
        <form action="cart" method="post">
            <input type="hidden" name="action" value="removeAll">
            <button type="submit" class="bg-green-500 hover:bg-green-700 text-white font-bold py-1 px-3 rounded">
                Home
            </button>
        </form>
    </div>
</body>
</html>
