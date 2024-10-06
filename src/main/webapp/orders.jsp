<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.webshop.model.order.Order" %>
<%@ page import="com.webshop.model.cart.Cart" %>
<%@ page import="java.util.List" %>
<%@ page import="com.webshop.model.user.UserRole" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Webshop Orders</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gray-100">

    <nav class="flex justify-between items-center p-4 bg-white shadow-md">
        <div class="flex space-x-4 items-center">
            <a href="${pageContext.request.contextPath}/items" class="text-blue-600 font-bold">
                Home
            </a>
            <%
                UserRole userRole = (UserRole) session.getAttribute("userRole");
                if (userRole == UserRole.ADMIN) {
            %>
            <a href="${pageContext.request.contextPath}/admin/manageUsers" class="text-blue-600 font-bold">
                Manage Users
            </a>
            <%
                }
            %>
            <%
                if (userRole == UserRole.ADMIN || userRole == UserRole.STOREMAN) {
            %>
            <a href="${pageContext.request.contextPath}/staff/deleteOrder" class="text-blue-600 font-bold">
                Manage Orders
            </a>
            <%
                }
            %>
        </div>
        <div class="flex space-x-4 items-center">
            <a href="${pageContext.request.contextPath}/cart.jsp" class="relative flex items-center">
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
            <h1 class="text-4xl font-bold text-center text-blue-600 mb-8">Available Orders</h1>

            <div class="flex justify-center mb-8">
                <form action="${pageContext.request.contextPath}/order" method="get" class="mr-4">
                    <button type="submit" class="bg-blue-500 hover:bg-blue-700 text-white font-bold py-2 px-4 rounded">
                        Show All Orders
                    </button>
                </form>
            </div>


            <div class="flex justify-center">
                <table class="table-auto w-full max-w-4xl bg-white shadow-md rounded-lg">
                    <thead>
                    <tr class="bg-blue-600 text-white">
                        <th class="px-4 py-2">Order ID</th>
                        <th class="px-4 py-2">Customer ID</th>
                        <th class="px-4 py-2">Total Price</th>
                        <th class="px-4 py-2">Date</th>
                        <th class="px-4 py-2"></th>
                    </tr>
                    </thead>
                    <tbody>
                    <%
                        List<Order> orders = (List<Order>) request.getAttribute("orders");
                        if (orders != null) {
                            for (Order order : orders) {
                    %>
                    <tr class="text-center border-b">
                        <td class="px-4 py-2"><%= order.getId() %></td>
                        <td class="px-4 py-2"><%= order.getUserId() %></td>
                        <td class="px-4 py-2">$<%= String.format("%.2f", order.getTotalPrice()) %></td>
                        <td class="px-4 py-2"><%= order.getDate() %></td>
                        <td class="px-4 py-2">
                            <div class="flex space-x-4">
                                <form action="${pageContext.request.contextPath}/staff/deleteOrder" method="post">
                                <input type="hidden" name="orderId" value="<%= order.getId() %>">
                                    <button type="submit" class="bg-green-500 hover:bg-green-700 text-white font-bold py-1 px-3 rounded w-32">
                                        Pack and Send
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
                        <td colspan="4" class="px-4 py-2 text-center text-red-500">No orders available.</td>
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
