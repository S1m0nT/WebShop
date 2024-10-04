package com.webshop.controller.servlets.staff;

import com.webshop.model.item.Item;
import com.webshop.model.item.ItemService;
import com.webshop.model.item.ItemServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/staff/updateItem")
public class StaffUpdateItem extends HttpServlet {

    private ItemService itemService = new ItemServiceImpl();

    @Override
    protected void doPost( HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int itemId = Integer.parseInt(request.getParameter("itemId"));
        String itemName = request.getParameter("itemName");
        String itemDescription = request.getParameter("itemDescription");
        double itemPrice = Double.parseDouble(request.getParameter("itemPrice"));
        int itemStock = Integer.parseInt(request.getParameter("itemStock"));

        Item item = new Item(itemId, itemName, itemDescription, itemPrice, itemStock);
        try {
            itemService.updateItem(item);
        } catch ( SQLException e) {
            throw new ServletException("Error updating item", e);
        }
        response.sendRedirect(request.getContextPath() + "/items");
    }
}

