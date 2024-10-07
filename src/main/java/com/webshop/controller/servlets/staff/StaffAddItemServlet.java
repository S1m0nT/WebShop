package com.webshop.controller.servlets.staff;

import com.webshop.model.item.Item;
import com.webshop.model.item.ItemDTO;
import com.webshop.model.item.ItemService;
import com.webshop.model.item.ItemServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

/**
 * The {@code StaffAddItemServlet} class handles HTTP requests for adding new
 * items
 * to the inventory by staff members. It processes both GET and POST requests.
 */
@WebServlet("/staff/addItem")
public class StaffAddItemServlet extends HttpServlet {

    private ItemService itemService = new ItemServiceImpl();

    /**
     * Handles HTTP GET requests to display the form for adding a new item.
     *
     * <p>
     * This method forwards the request to the staffAddItem.jsp page, which contains
     * the form for entering item details.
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
     *                          the request
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/staffAddItem.jsp").forward(request, response);
    }

    /**
     * Handles HTTP POST requests for adding a new item to the inventory.
     *
     * <p>
     * This method retrieves item details from the request parameters, creates a new
     * {@code Item} object, and calls the {@code addItem} method of the
     * {@code ItemService}
     * to save the item in the database. After successfully adding the item, it
     * redirects
     * the user to the items page.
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
     *                          the request
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String description = request.getParameter("description");
        String category = request.getParameter("category");
        double price = Double.parseDouble(request.getParameter("price"));
        int stock = Integer.parseInt(request.getParameter("stock"));

        ItemDTO newItem = new ItemDTO(name, description, category, price, stock);

        try {
            itemService.addItem(newItem);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        response.sendRedirect(request.getContextPath() + "/items");
    }
}
