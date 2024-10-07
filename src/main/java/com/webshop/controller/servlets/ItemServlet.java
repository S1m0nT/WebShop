package com.webshop.controller.servlets;

import com.webshop.model.item.Item;
import com.webshop.model.item.ItemDTO;
import com.webshop.model.item.ItemService;
import com.webshop.model.item.ItemServiceImpl;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * The {@code ItemServlet} class handles requests related to items,
 * including retrieving the list of all items and adding new items.
 * It interacts with the {@link ItemService} to perform item-related operations.
 */
@WebServlet("/items")
@AllArgsConstructor
@NoArgsConstructor
public class ItemServlet extends HttpServlet {

    private ItemService itemService;

    /**
     * Initializes the servlet by setting up the {@link ItemService} implementation.
     *
     * @throws ServletException if an error occurs during initialization
     */
    @Override
    public void init() throws ServletException {
        this.itemService = new ItemServiceImpl();
    }

    /**
     * Handles GET requests to retrieve all items.
     * It retrieves the list of items from the database and forwards the request to
     * the home page.
     *
     * @param request  the HTTP request
     * @param response the HTTP response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an input or output error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            List<ItemDTO> items = itemService.getAllItems();
            request.setAttribute("items", items);
            RequestDispatcher dispatcher = request.getRequestDispatcher("/home.jsp");
            dispatcher.forward(request, response);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    /**
     * Handles POST requests to add a new item.
     * It collects item details from the request, creates a new {@link Item} object,
     * and adds it to the database.
     *
     * @param request  the HTTP request containing item details
     * @param response the HTTP response
     * @throws ServletException if a database error occurs
     * @throws IOException      if an input or output error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String name = request.getParameter("name");
            String description = request.getParameter("description");
            String category = request.getParameter( "category" );
            double price = Double.parseDouble(request.getParameter("price"));
            int stock = Integer.parseInt(request.getParameter("stock"));

            ItemDTO newItem = new ItemDTO(id, name, description, category, price, stock);
            itemService.addItem(newItem);

            response.sendRedirect("items");
        } catch (SQLException e) {
            throw new ServletException("Database error: " + e.getMessage());
        }
    }
}
