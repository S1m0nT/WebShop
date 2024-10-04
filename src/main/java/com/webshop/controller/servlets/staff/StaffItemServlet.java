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

@WebServlet("/staff/editItem")
public class StaffItemServlet extends HttpServlet {

    private ItemService itemService = new ItemServiceImpl(  );

    @Override
    protected void doGet( HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int itemId = Integer.parseInt(request.getParameter("itemId"));
        Item item = null;
        try {
            item = itemService.getItem(itemId);
        } catch ( SQLException e ) {
            throw new RuntimeException( e );
        }

        request.setAttribute("item", item);
        request.getRequestDispatcher("/editItem.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int itemId = Integer.parseInt(request.getParameter("itemId"));
        String itemName = request.getParameter("itemName");
        String itemDescription = request.getParameter("itemDescription");
        double itemPrice = Double.parseDouble(request.getParameter("itemPrice"));
        int itemStock = Integer.parseInt(request.getParameter("itemStock"));

        Item item = new Item(itemId, itemName, itemDescription, itemPrice, itemStock);
        try {
            itemService.updateItem(item);
        } catch ( SQLException e ) {
            throw new RuntimeException( e );
        }

        response.sendRedirect("items");
    }


}
