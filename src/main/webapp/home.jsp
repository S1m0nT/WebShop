<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.webshop.model.cart.Cart" %>
<%@ page import="java.util.List" %>
<%@ page import="com.webshop.model.user.UserRole" %>
<%@ page import="com.webshop.model.item.ItemDTO" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Webshop Items</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gray-100">

    <nav class="flex justify-between items-center p-4 bg-white shadow-md">

        <div class="flex space-x-4">
            <a href="items?" class="text-blue-600 font-bold">
                Home
            </a>
            <%
                UserRole userRole = (UserRole) session.getAttribute("userRole");
                if (userRole == UserRole.ADMIN) {
            %>
            <a href="admin/manageUsers?" class="text-blue-600 font-bold">
                Manage Users
            </a>
            <%
                }
            %>
            <%
                if (userRole == UserRole.ADMIN || userRole == UserRole.STOREMAN) {
            %>
            <a href="${pageContext.request.contextPath}/staff/manageOrders" class="text-blue-600 font-bold">
                Manage Orders
            </a>

            <%
                }
            %>
        </div>
        <div class="flex space-x-4 items-center">

            <a href="cart.jsp" class="relative">
                <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor" class="size-6">
                    <path stroke-linecap="round" stroke-linejoin="round" d="M2.25 3h1.386c.51 0 .955.343 1.087.835l.383 1.437M7.5 14.25a3 3 0 0 0-3 3h15.75m-12.75-3h11.218c1.121-2.3 2.1-4.684 2.924-7.138a60.114 60.114 0 0 0-16.536-1.84M7.5 14.25 5.106 5.272M6 20.25a.75.75 0 1 1-1.5 0 .75.75 0 0 1 1.5 0Zm12.75 0a.75.75 0 1 1-1.5 0 .75.75 0 0 1 1.5 0Z" />
                </svg>
            </a>

            <a href="#" class="bg-red-500 hover:bg-red-700 text-white font-bold py-2 px-4 rounded"
               onclick="if (confirm('Are you sure you want to logout?')) { window.location.href = 'logout'; } return false;">
                Logout
            </a>

        </div>


    </nav>



    <div class="container mx-auto py-12">
            <h1 class="text-4xl font-bold text-center text-blue-600 mb-8">Available Items</h1>

            <div class="flex justify-center mb-8">
                <form action="items" method="get" class="mr-4">
                    <button type="submit" class="bg-blue-500 hover:bg-blue-700 text-white font-bold py-2 px-4 rounded">
                        Show All Products
                    </button>
                </form>
                <%
                    if (userRole == UserRole.ADMIN || userRole == UserRole.STOREMAN) {
                %>
                <a href="staff/addItem" class="bg-green-500 hover:bg-green-700 text-white font-bold py-2 px-4 rounded ml-4">
                    Add New Item
                </a>
                <%
                    }
                %>
            </div>


            <div class="flex justify-center">
                <table class="table-auto w-full max-w-4xl bg-white shadow-md rounded-lg">
                    <thead>
                    <tr class="bg-blue-600 text-white">
                        <th class="px-4 py-2">Item Name</th>
                        <th class="px-4 py-2">Description</th>
                        <th class="px-4 py-2">Category</th>
                        <th class="px-4 py-2">Price</th>
                        <th class="px-4 py-2">Stock</th>
                        <th class="px-4 py-2"></th>
                    </tr>
                    </thead>
                    <tbody>
                    <%
                        List< ItemDTO > items = (List<ItemDTO>) request.getAttribute("items");
                        if (items != null) {
                            for (ItemDTO item : items) {
                    %>
                    <tr class="text-center border-b">
                        <td class="px-4 py-2"><%= item.getName() %></td>
                        <td class="px-4 py-2"><%= item.getDescription() %></td>
                        <td class="px-4 py-2"><%= item.getCategory() %></td>
                        <td class="px-4 py-2">$<%= item.getPrice() %></td>
                        <td class="px-4 py-2"><%= item.getStock() %></td>
                        <td class="px-4 py-2">
                            <div class="flex space-x-4">
                                <form action="cart" method="post">
                                    <input type="hidden" name="id" value="<%= item.getId() %>">
                                    <input type="hidden" name="name" value="<%= item.getName() %>">
                                    <input type="hidden" name="description" value="<%= item.getDescription() %>">
                                    <input type="hidden" name="category" value="<%= item.getCategory() %>">
                                    <input type="hidden" name="price" value="<%= item.getPrice() %>">
                                    <input type="hidden" name="stock" value="<%= item.getStock() %>">
                                    <input type="hidden" name="action" value="add">
                                    <button type="submit" class="bg-green-500 hover:bg-green-700 text-white font-bold py-1 px-3 rounded w-32">
                                        Add To Cart
                                    </button>
                                </form>

                                <%
                                    if (userRole == UserRole.ADMIN || userRole == UserRole.STOREMAN) {
                                %>
                                <form action="staff/editItem" method="get">
                                    <input type="hidden" name="itemId" value="<%= item.getId() %>">
                                    <button type="submit" class="bg-yellow-500 hover:bg-yellow-700 text-white font-bold py-1 px-3 rounded w-32">
                                        Edit
                                    </button>
                                </form>
                                <%
                                    }
                                %>
                            </div>

                        </td>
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
