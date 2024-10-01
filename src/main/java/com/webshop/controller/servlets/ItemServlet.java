package com.webshop.controller.servlets;

import com.webshop.model.item.Item;
import com.webshop.model.item.ItemDAO;
import com.webshop.model.item.ItemService;
import com.webshop.model.item.ItemServiceImpl;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/items")
public class ItemServlet extends HttpServlet {

    private ItemService itemService;

    @Override
    public void init() throws ServletException {
        this.itemService = new ItemServiceImpl(new ItemDAO());
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            List<Item> items = itemService.getAllItems();
            request.setAttribute("items", items);
            RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/jsp/items.jsp");
            dispatcher.forward(request, response);

        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            // Hämta formdata
            int id = Integer.parseInt( request.getParameter( "id" ) );
            String name = request.getParameter("name");
            String description = request.getParameter("description");
            double price = Double.parseDouble(request.getParameter("price"));
            int stock = Integer.parseInt( request.getParameter( "stock" ) );

            // Skapa ett nytt Item-objekt och lägg till det i databasen
            Item newItem = new Item(id,name, description, price,stock);
            itemService.addItem(newItem);

            // Omdirigera till produktsidan
            response.sendRedirect("items");

        } catch (SQLException e) {
            // Skicka felmeddelande vid SQL-fel
            throw new ServletException("Database error: " + e.getMessage());
        }
    }

}
