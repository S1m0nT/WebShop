package com.webshop.controller.servlets;

import com.webshop.model.user.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * The {@code UserServlet} class handles HTTP requests related to user
 * management.
 * It provides functionality to retrieve a list of users and to add new users.
 */
@WebServlet("/users")
@AllArgsConstructor
@NoArgsConstructor
public class UserServlet extends HttpServlet {

    private UserService userService;

    /**
     * Initializes the servlet and its dependencies.
     *
     * @throws ServletException if an error occurs during servlet initialization
     */
    @Override
    public void init() throws ServletException {
        this.userService = new UserServiceImpl();
    }

    /**
     * Handles GET requests to retrieve all users and forward them to a JSP page.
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
            List<UserDTO> users = userService.getAllUsers();
            request.setAttribute("users", users);
            RequestDispatcher dispatcher = request.getRequestDispatcher("users.jsp");
            dispatcher.forward(request, response);

        } catch (SQLException e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Database error: " + e.getMessage());
        }
    }

    /**
     * Handles POST requests to add a new user.
     *
     * @param request  the HTTP request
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
            userService.addUser(username, password);
            response.sendRedirect("home.jsp");
        } catch (SQLException e) {
            response.sendRedirect("register.jsp?error=1");
        }
    }

}
