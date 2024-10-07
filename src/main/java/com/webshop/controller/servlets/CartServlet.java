package com.webshop.controller.servlets;

import com.webshop.model.cart.Cart;
import com.webshop.model.item.ItemDTO;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.util.List;

/**
 * The {@code CartServlet} class handles requests related to the shopping cart,
 * including viewing items in the cart and adding/removing items.
 */
@WebServlet("/cart")
@AllArgsConstructor
@NoArgsConstructor
public class CartServlet extends HttpServlet {

    private Cart cart;

    /**
     * Initializes the servlet by creating a new {@link Cart} instance.
     *
     * @throws ServletException if an error occurs during initialization
     */
    @Override
    public void init() throws ServletException {
        this.cart = new Cart();
    }

    /**
     * Handles GET requests to display the items in the cart.
     * It retrieves the list of items, the total price, and the total number of
     * items in the cart,
     * and forwards the request to the cart view page.
     *
     * @param request  the HTTP request
     * @param response the HTTP response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an input or output error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List< ItemDTO > items = cart.getItems();
        double totalPrice = cart.getTotalPrice();
        int totalItems = items.size();

        request.setAttribute("cartItems", items);
        request.setAttribute("totalPrice", totalPrice);
        request.setAttribute("totalItems", totalItems);

        RequestDispatcher dispatcher = request.getRequestDispatcher("/cart.jsp");
        dispatcher.forward(request, response);
    }

    /**
     * Handles POST requests to add or remove items from the cart.
     * Depending on the action parameter ("add" or "remove"), it either adds the
     * item to the cart
     * or removes it and then redirects to the appropriate page.
     *
     * @param request  the HTTP request containing item details and action
     * @param response the HTTP response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an input or output error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if ("removeAll".equals(action)) {
            cart.removeAllItemsFromCart();
            request.setAttribute("message", "All items removed from cart!");
            response.sendRedirect("cart?");
            return;
        }

        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String description = request.getParameter("description");
        String category = request.getParameter( "category" );
        double price = Double.parseDouble(request.getParameter("price"));
        int stock = Integer.parseInt(request.getParameter("stock"));

        ItemDTO newItem = new ItemDTO(id, name, description, category, price, stock);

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
