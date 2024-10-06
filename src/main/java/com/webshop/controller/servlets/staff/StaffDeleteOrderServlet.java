package com.webshop.controller.servlets.staff;

import com.webshop.model.order.OrderService;
import com.webshop.model.order.OrderServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

/**
 * The {@code AdminDeleteUserServlet} class handles requests for deleting orders
 * from the system by staff members. This servlet processes HTTP POST requests
 * made to the {@code /staff/deleteOrder} endpoint.
 *
 * <p>
 * Upon receiving a request, it extracts the order id of the order to be
 * deleted,
 * calls the {@code OrderService} to perform the deletion, and then redirects
 * the
 * admin back to the order management page.
 * </p>
 */
@WebServlet("/staff/deleteOrder")
public class StaffDeleteOrderServlet extends HttpServlet {

    private OrderService orderService = new OrderServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Hantera GET-förfrågan för att visa orders som kan tas bort
        request.getRequestDispatcher("/orders.jsp").forward(request, response);
    }

    /**
     * Handles HTTP POST requests to delete a order.
     *
     * <p>
     * This method retrieves the order_id parameter from the request, attempts to
     * delete the specified order using the {@code OrderService}, and redirects the
     * user back to the manage orders page. If an error occurs during the deletion
     * process, a {@code ServletException} is thrown.
     * </p>
     *
     * @param request  the {@code HttpServletRequest} object that contains the
     *                 request
     *                 made by the client
     * @param response the {@code HttpServletResponse} object that contains the
     *                 response
     *                 to send to the client
     * @throws ServletException if an error occurs while handling the request or
     *                          during
     *                          the deletion process
     * @throws IOException      if an input or output error occurs while processing
     *                          the
     *                          request
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int orderId = Integer.parseInt(request.getParameter("orderId"));

        try {
            orderService.deleteOrder(orderId);
            response.sendRedirect(request.getContextPath() + "/orders.jsp");
        } catch (SQLException e) {
            throw new ServletException("Error deleting order", e);
        }
    }

}
