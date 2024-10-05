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

@WebServlet("/staff/addItem")
public class StaffAddItemServlet extends HttpServlet {

    private ItemService itemService = new ItemServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/staffAddItem.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String description = request.getParameter("description");
        String category = request.getParameter( "category" );
        double price = Double.parseDouble(request.getParameter("price"));
        int stock = Integer.parseInt(request.getParameter("stock"));

        Item newItem = new Item(name, description, category, price, stock);

        try {
            itemService.addItem(newItem);
        } catch ( SQLException e) {
            throw new ServletException(e);
        }
        response.sendRedirect(request.getContextPath() + "/items");
    }
}

