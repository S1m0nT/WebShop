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
 * The {@code StaffItemServlet} is a servlet responsible for handling requests
 * to view and update an item for staff members. It allows retrieving the item
 * details
 * and forwarding them to an edit page, and also handles updating item details.
 */
@WebServlet("/staff/editItem")
public class StaffItemServlet extends HttpServlet {

    private ItemService itemService = new ItemServiceImpl();

    /**
     * Handles the HTTP GET request to retrieve an item's details by its ID.
     * The item information is then set as a request attribute and forwarded to
     * the {@code editItem.jsp} page for staff to view and edit the item details.
     *
     * @param request  the HTTP request containing the item ID
     * @param response the HTTP response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an input or output error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int itemId = Integer.parseInt(request.getParameter("itemId"));
        ItemDTO item;
        try {
            item = itemService.getItem(itemId);
        } catch (SQLException e) {
            throw new RuntimeException("Error retrieving item: " + e.getMessage(), e);
        }

        request.setAttribute("item", item);
        request.getRequestDispatcher("/editItem.jsp").forward(request, response);
    }

    /**
     * Handles the HTTP POST request to update an item.
     * It reads the item details from the request parameters, creates an
     * {@code Item} object,
     * and then updates the item in the database using the {@link ItemService}.
     * Upon successful update, it redirects the user to the items list page.
     *
     * @param request  the HTTP request containing item details to be updated
     * @param response the HTTP response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an input or output error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int itemId = Integer.parseInt(request.getParameter("itemId"));
        String itemName = request.getParameter("itemName");
        String itemDescription = request.getParameter("itemDescription");
        String itemCategory = request.getParameter( "itemCategory" );
        double itemPrice = Double.parseDouble(request.getParameter("itemPrice"));
        int itemStock = Integer.parseInt(request.getParameter("itemStock"));

        System.out.println("category is: " + itemCategory );

        ItemDTO item = new ItemDTO(itemId, itemName, itemDescription, itemCategory, itemPrice, itemStock);
        try {
            itemService.updateItem(item);
        } catch (SQLException e) {
            throw new RuntimeException("Error updating item: " + e.getMessage(), e);
        }

        response.sendRedirect("items");
    }
}
