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
 * The {@code StaffUpdateItem} servlet handles requests to update item details
 * by staff members. It updates the item details in the database and redirects
 * to the items page after a successful update.
 */
@WebServlet("/staff/updateItem")
public class StaffUpdateItem extends HttpServlet {

    private ItemService itemService = new ItemServiceImpl();

    /**
     * Processes the HTTP POST request to update an item's details.
     * It retrieves the item's ID, name, description, price, and stock from the
     * request,
     * updates the item using the {@link ItemService}, and redirects to the items
     * page.
     *
     * @param request  the HTTP request containing item details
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

        ItemDTO item = new ItemDTO(itemId, itemName, itemDescription, itemCategory, itemPrice, itemStock);
        try {
            itemService.updateItem(item);
        } catch (SQLException e) {
            throw new ServletException("Error updating item", e);
        }
        response.sendRedirect(request.getContextPath() + "/items");
    }
}
