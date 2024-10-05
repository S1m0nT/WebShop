package com.webshop.controller.servlets;

import com.webshop.model.cart.Cart;
import com.webshop.model.item.Item;
import com.webshop.model.item.ItemDAO;
import com.webshop.model.item.ItemService;
import com.webshop.model.item.ItemServiceImpl;
import com.webshop.model.utils.DatabaseConnection;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/cart")
@AllArgsConstructor
@NoArgsConstructor

public class CartServlet extends HttpServlet {

    private Cart cart;

    @Override
    public void init() throws ServletException {
        this.cart = new Cart();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Item> items = cart.getItems();
        double totalPrice = cart.getTotalPrice();
        int totalItems = items.size();
        request.setAttribute("cartItems", items);
        request.setAttribute("totalPrice", totalPrice);
        request.setAttribute("totalItems", totalItems);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/cart.jsp");
        dispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String description = request.getParameter("description");
        double price = Double.parseDouble(request.getParameter("price"));
        int stock = Integer.parseInt(request.getParameter("stock"));

        Item newItem = new Item(id, name, description, price, stock);

        if ("add".equals(action)) {
            if (cart.addItemToCart(newItem)) {
                request.setAttribute("message", "Item added to cart!");
                response.sendRedirect("items?");
            } else {
                request.setAttribute("message", "Item cannot be added to cart!");
                response.sendRedirect("noItemLeft.jsp");
            }

        } else if ("remove".equals(action)) {
            cart.removeItemFromCart(newItem);
            request.setAttribute("message", "Item removed from cart!");
            response.sendRedirect("cart?");
        }

    }
}
