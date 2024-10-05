package com.webshop.controller.servlets.admin;

import com.webshop.model.user.UserRole;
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
 * The {@code AdminUpdateUserServlet} class handles requests from administrators
 * to update
 * a user's role in the system. It allows admins to change a user's role by
 * selecting a new
 * role and updating the system accordingly.
 *
 * <p>
 * This servlet maps to the {@code /admin/updateUserRole} URL and processes POST
 * requests to
 * update the user's role.
 * </p>
 */
@WebServlet("/admin/updateUserRole")
public class AdminUpdateUserServlet extends HttpServlet {

    private UserService userService = new UserServiceImpl();

    /**
     * Handles the HTTP {@code POST} method for updating a user's role.
     * 
     * <p>
     * The servlet retrieves the {@code username} and the new {@code role} from the
     * request,
     * updates the user's role using the {@code UserService}, and redirects the
     * administrator
     * back to the user management page.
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
     *                          the POST request
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String roleParam = request.getParameter("role");

        try {
            UserRole newRole = UserRole.valueOf(roleParam);
            userService.changeUserRole(username, newRole);

            // Redirect to the user management page after successfully updating the role
            response.sendRedirect("manageUsers");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            // Log the exception and handle any SQL errors here
        }
    }
}
