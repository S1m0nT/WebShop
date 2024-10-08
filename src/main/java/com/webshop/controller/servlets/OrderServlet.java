package com.webshop.controller.servlets;

import com.webshop.model.item.Item;
import com.webshop.model.item.ItemDTO;
import com.webshop.model.order.Order;
import com.webshop.model.order.OrderDTO;
import com.webshop.model.order.OrderService;
import com.webshop.model.order.OrderServiceImpl;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * The {@code OrderServlet} class handles HTTP requests for creating and
 * retrieving orders.
 * It manages the order creation process and interacts with the
 * {@link OrderService} to
 * perform necessary operations on order data.
 */
@WebServlet("/order")
public class OrderServlet extends HttpServlet {

    private OrderService orderService;

    /**
     * Initializes the servlet by creating a new {@link OrderService} instance.
     *
     * @throws ServletException if an error occurs during initialization
     */
    @Override
    public void init() throws ServletException {
        this.orderService = new OrderServiceImpl();
    }

    /**
     * Handles HTTP POST requests for creating a new order.
     *
     * <p>
     * This method retrieves the user ID and item details from the request,
     * creates an {@code Order} object, and calls the {@code insertOrder}
     * method to save the order in the database. It then redirects the user
     * to the order confirmation page or displays an error message based on
     * the outcome.
     * </p>
     *
     * @param request  the {@code HttpServletRequest} object that contains the
     *                 request made by the client
     * @param response the {@code HttpServletResponse} object that contains the
     *                 response to send to the client
     * @throws ServletException if an error occurs while handling the request
     * @throws IOException      if an input or output error occurs while processing
     *                          the request
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int userId = Integer.parseInt(request.getParameter("userId"));
            double totalPrice = Double.parseDouble(request.getParameter("totalPrice"));
            List<ItemDTO> items = new ArrayList<>();

            int itemCount = 0;
            while (request.getParameter("items[" + itemCount + "].itemId") != null) {
                itemCount++;
            }

            // Retrieve items based on the count
            for (int i = 0; i < itemCount; i++) {
                String itemIdStr = request.getParameter("items[" + i + "].itemId");
                String quantityStr = request.getParameter("items[" + i + "].quantity");

                if (itemIdStr != null && quantityStr != null) {
                    ItemDTO item = new ItemDTO();
                    item.setId(Integer.parseInt(itemIdStr));
                    item.setStock(Integer.parseInt(quantityStr)); // Assuming stock refers to the quantity
                    items.add(item);
                }
            }

            // Create a new order
            OrderDTO order = new OrderDTO(userId, totalPrice, items);

            orderService.addOrder(order);
            response.sendRedirect("orderplaced.jsp");
        } catch (SQLException e) {
            throw new ServletException("Database error: " + e.getMessage());
        }
    }

    /**
     * Handles HTTP GET requests for retrieving all orders.
     *
     * <p>
     * This method fetches all orders from the database and forwards the request
     * to the {@code orders.jsp} page to display the list of orders.
     * </p>
     *
     * @param request  the {@code HttpServletRequest} object that contains the
     *                 request made by the client
     * @param response the {@code HttpServletResponse} object that contains the
     *                 response to send to the client
     * @throws ServletException if an error occurs while handling the request
     * @throws IOException      if an input or output error occurs while processing
     *                          the request
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            List<OrderDTO> orders = orderService.getAllOrders();
            request.setAttribute("orders", orders);
            RequestDispatcher dispatcher = request.getRequestDispatcher("/orders.jsp");
            dispatcher.forward(request, response);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
