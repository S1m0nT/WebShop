<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.webshop.model.item.Item" %>
<%@ page import="java.util.List" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Webshop Items</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gray-100">
    <div class="container mx-auto py-12">
        <h1 class="text-4xl font-bold text-center text-blue-600 mb-8">Available Items</h1>

        <div class="flex justify-center mb-8">
            <form action="items" method="get" class="mr-4">
                <button type="submit" class="bg-blue-500 hover:bg-blue-700 text-white font-bold py-2 px-4 rounded">
                    Show All Products
                </button>
            </form>

            <a href="${pageContext.request.contextPath}/admin/manageUsers"
               class="bg-blue-500 hover:bg-blue-700 text-white font-bold py-2 px-4 rounded">
                Manage Users
            </a>
        </div>


        <div class="flex justify-center">
            <table class="table-auto w-full max-w-4xl bg-white shadow-md rounded-lg">
                <thead>
                    <tr class="bg-blue-600 text-white">
                        <th class="px-4 py-2">Item Name</th>
                        <th class="px-4 py-2">Description</th>
                        <th class="px-4 py-2">Price</th>
                        <th class="px-4 py-2">Stock</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        List<Item> items = (List<Item>) request.getAttribute("items");
                        if (items != null) {
                            for (Item item : items) {
                    %>
                    <tr class="text-center border-b">
                        <td class="px-4 py-2"><%= item.getName() %></td>
                        <td class="px-4 py-2"><%= item.getDescription() %></td>
                        <td class="px-4 py-2">$<%= item.getPrice() %></td>
                        <td class="px-4 py-2"><%= item.getStock() %></td>
                    </tr>
                    <%
                            }
                        } else {
                    %>
                    <tr>
                        <td colspan="4" class="px-4 py-2 text-center text-red-500">No items available.</td>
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
