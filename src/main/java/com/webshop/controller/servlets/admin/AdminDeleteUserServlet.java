package com.webshop.controller.servlets.admin;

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
 * The {@code AdminDeleteUserServlet} class handles requests for deleting users
 * from the system by admin users. This servlet processes HTTP POST requests
 * made to the {@code /admin/deleteUser} endpoint.
 *
 * <p>
 * Upon receiving a request, it extracts the username of the user to be deleted,
 * calls the {@code UserService} to perform the deletion, and then redirects the
 * admin back to the user management page.
 * </p>
 */
@WebServlet("/admin/deleteUser")
public class AdminDeleteUserServlet extends HttpServlet {

    private UserService userService = new UserServiceImpl();

    /**
     * Handles HTTP POST requests to delete a user.
     *
     * <p>
     * This method retrieves the username parameter from the request, attempts to
     * delete the specified user using the {@code UserService}, and redirects the
     * user back to the manage users page. If an error occurs during the deletion
     * process, a {@code ServletException} is thrown.
     * </p>
     *
     * @param request  the {@code HttpServletRequest} object that contains the
     *                 request
     *                 made by the client
     * @param response the {@code HttpServletResponse} object that contains the
     *                 response
     *                 to send to the client
     * @throws ServletException if an error occurs while handling the request or
     *                          during
     *                          the deletion process
     * @throws IOException      if an input or output error occurs while processing
     *                          the
     *                          request
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");

        try {
            userService.deleteUser(username);
            response.sendRedirect("manageUsers");
        } catch (SQLException e) {
            throw new ServletException("Error deleting user", e);
        }
    }

}
