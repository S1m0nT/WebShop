package com.webshop.controller.servlets;

import com.webshop.model.user.UserDAO;
import com.webshop.model.user.UserService;
import com.webshop.model.user.UserServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

/**
 * The {@code RegisterUserServlet} class handles HTTP requests for user
 * registration.
 * It processes the registration form submissions and communicates with the
 * UserService
 * to create new users.
 */
@WebServlet("/register")
public class RegisterUserServlet extends HttpServlet {

    private UserService userService;

    /**
     * Initializes the servlet and its dependencies.
     *
     * @throws ServletException if an error occurs during servlet initialization
     */
    @Override
    public void init() throws ServletException {
        UserDAO userDAO = new UserDAO();
        userService = new UserServiceImpl(userDAO);
    }

    /**
     * Handles POST requests to register a new user.
     *
     * @param request  the HTTP request containing the registration details
     * @param response the HTTP response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an input or output error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try {
            System.out.println("Attempting to add user from servlet");
            if (userService.addUser(username, password)) {
                response.sendRedirect("register.jsp?success=1");
            } else {
                response.sendRedirect("register.jsp?error=2");
            }
        } catch (SQLException e) {
            response.sendRedirect("register.jsp?error=1");
        }
    }
}
