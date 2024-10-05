package com.webshop.controller.servlets;

import com.mysql.cj.x.protobuf.MysqlxDatatypes.Array;
import com.webshop.model.cart.Cart;
import com.webshop.model.item.Item;
import com.webshop.model.order.Order;
import com.webshop.model.order.OrderDAO;
import com.webshop.model.order.OrderService;
import com.webshop.model.order.OrderServiceImpl;
import com.webshop.model.user.User;
import com.webshop.model.user.UserDAO;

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
 * The {@code OrderServlet} class handles HTTP requests for creating orders.
 */
@WebServlet("/order")
public class OrderServlet extends HttpServlet {

    private OrderDAO orderDAO = new OrderDAO();
    private UserDAO userDAO = new UserDAO();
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
     *                 request
     *                 made by the client
     * @param response the {@code HttpServletResponse} object that contains the
     *                 response
     *                 to send to the client
     * @throws ServletException if an error occurs while handling the request
     * @throws IOException      if an input or output error occurs while processing
     *                          the
     *                          request
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int userId = Integer.parseInt(request.getParameter("userId"));
            double totalPrice = Double.parseDouble(request.getParameter("totalPrice"));
            List<Item> items = new ArrayList<>();

            // Retrieve items from the request
            String[] itemIds = request.getParameterValues("items[*].itemId");
            String[] quantities = request.getParameterValues("items[*].quantity");

            if (itemIds != null && quantities != null) {
                for (int i = 0; i < itemIds.length; i++) {
                    Item item = new Item();
                    item.setId(Integer.parseInt(itemIds[i]));
                    item.setStock(Integer.parseInt(quantities[i])); // Assuming stock refers to the quantity
                    items.add(item);
                }
            }

            // Create a new order
            Order order = new Order(userId, totalPrice, items);

            orderService.addOrder(order);
            response.sendRedirect("home.jsp");
        } catch (SQLException e) {
            throw new ServletException("Database error: " + e.getMessage());
        }
    }
}
