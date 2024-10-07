package com.webshop.controller.servlets.admin;

import com.webshop.model.user.UserDTO;
import com.webshop.model.user.UserService;
import com.webshop.model.user.UserServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * The {@code AdminManageUserServlet} class handles requests related to user
 * management
 * for administrators. It retrieves a list of all users and forwards the
 * information
 * to the admin management page.
 *
 * <p>
 * This servlet maps to the {@code /admin/manageUsers} URL and processes GET
 * requests
 * to display a list of users to the administrator for management purposes.
 * </p>
 */
@WebServlet("/admin/manageUsers")
public class AdminManageUserServlet extends HttpServlet {

    private UserService userService = new UserServiceImpl();

    /**
     * Handles the HTTP {@code GET} method to display the list of all users.
     * 
     * <p>
     * The method retrieves all users from the {@code UserService}, sets the user
     * list
     * as a request attribute, and forwards the request to the
     * {@code adminManageUsers.jsp}
     * page for displaying the user information.
     * </p>
     *
     * @param request  the {@code HttpServletRequest} object that contains the
     *                 request
     *                 the client made to the servlet
     * @param response the {@code HttpServletResponse} object that contains the
     *                 response
     *                 the servlet returns to the client
     * @throws ServletException if an input or output error occurs during the
     *                          servlet processing
     * @throws IOException      if an input or output error is detected when the
     *                          servlet handles
     *                          the GET request
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            List< UserDTO > users = userService.getAllUsers();
            request.setAttribute("users", users);
            request.getRequestDispatcher("/adminManageUsers.jsp").forward(request, response);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
