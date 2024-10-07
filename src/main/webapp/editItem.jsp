<%@ page import="com.webshop.model.item.ItemDTO" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    ItemDTO item = (ItemDTO ) request.getAttribute("item");
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Edit Item</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gray-100">

<div class="container mx-auto py-12">
    <h1 class="text-4xl font-bold text-center text-blue-600 mb-8">Edit Item</h1>

    <form action="updateItem" method="post" class="bg-white p-6 rounded-lg shadow-md">
        <input type="hidden" name="itemId" value="<%= item.getId() %>">

        <div class="mb-4">
            <label for="name" class="block text-gray-700 font-bold mb-2">Item Name:</label>
            <input type="text" id="name" name="itemName" value="<%= item.getName() %>" class="w-full px-4 py-2 border rounded-lg">
        </div>

        <div class="mb-4">
            <label for="description" class="block text-gray-700 font-bold mb-2">Description:</label>
            <textarea id="description" name="itemDescription" class="w-full px-4 py-2 border rounded-lg"><%= item.getDescription() %></textarea>
        </div>

        <div class="mb-4">
            <label for="category" class="block text-gray-700 font-bold mb-2">Category:</label>
            <textarea id="category" name="itemCategory" class="w-full px-4 py-2 border rounded-lg"><%= item.getCategory() %></textarea>
        </div>

        <div class="mb-4">
            <label for="price" class="block text-gray-700 font-bold mb-2">Price:</label>
            <input type="text" id="price" name="itemPrice" value="<%= item.getPrice() %>" class="w-full px-4 py-2 border rounded-lg">
        </div>

        <div class="mb-4">
            <label for="stock" class="block text-gray-700 font-bold mb-2">Stock:</label>
            <input type="number" id="stock" name="itemStock" value="<%= item.getStock() %>" class="w-full px-4 py-2 border rounded-lg">
        </div>

        <a href="../items?" class="bg-gray-500 hover:bg-gray-700 text-white font-bold py-2 px-4 rounded ml-2 w-40">
            Back to Home
        </a>

        <button type="submit" class="bg-blue-500 hover:bg-blue-700 text-white font-bold py-2 px-4 rounded ml-2 w-40">
            Save Changes
        </button>
    </form>
</div>

</body>
</html>
