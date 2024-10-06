package com.webshop.controller.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * The {@code LogoutServlet} class handles HTTP requests for logging out users.
 * It manages the logout process by invalidating the user session and
 * redirecting
 * the user to the login page.
 */
@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    /**
     * Handles HTTP GET requests for logging out the user.
     *
     * <p>
     * This method invalidates the user's session by setting the user and user role
     * attributes to null. After clearing the session, it redirects the user to
     * the login page.
     * </p>
     *
     * @param request  the {@code HttpServletRequest} object that contains the
     *                 request made by the client
     * @param response the {@code HttpServletResponse} object that contains the
     *                 response to send to the client
     * @throws ServletException if an error occurs while handling the request
     * @throws IOException      if an input or output error occurs while processing
     *                          the request
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Clear the user and user role attributes from the session
        request.getSession().setAttribute("user", null);
        request.getSession().setAttribute("userRole", null);

        // Redirect the user to the login page
        response.sendRedirect("login.jsp");
    }
}
