package com.webshop.controller.servlets;

import com.webshop.model.user.UserDTO;
import com.webshop.model.user.UserService;
import com.webshop.model.user.UserServiceImpl;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;

/**
 * The {@code LoginServlet} class handles user login requests.
 * It authenticates the user credentials and, if valid, creates a session
 * for the logged-in user.
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private UserService userService = new UserServiceImpl();

    /**
     * Processes POST requests for user login.
     * It verifies the username and password provided by the user,
     * and redirects to the homepage if authentication is successful,
     * or back to the login page with an error message otherwise.
     *
     * @param request  the HTTP request containing login credentials
     * @param response the HTTP response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an input or output error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Extract login credentials from the request
        String username = request.getParameter("username").trim();
        String password = request.getParameter("password").trim();

        // Authenticate the userDTO
        UserDTO userDTO = userService.authenticateUser(username, password);

        if (userDTO != null) {
            // Create a session and set userDTO details as session attributes
            HttpSession session = request.getSession();
            session.setAttribute("username", userDTO.getUsername());
            session.setAttribute("userRole", userDTO.getUserRole());
            session.setAttribute("userId", userDTO.getId());
            response.sendRedirect("home.jsp"); // Redirect to homepage
        } else {
            response.sendRedirect("login.jsp?error=1"); // Redirect to login page with error
        }
    }
}
