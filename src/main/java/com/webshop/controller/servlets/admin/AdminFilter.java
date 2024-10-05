package com.webshop.controller.servlets.admin;

import com.webshop.model.user.UserRole;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * The {@code AdminFilter} class is a servlet filter that restricts access to
 * admin
 * resources based on user roles. It ensures that only users with the ADMIN role
 * can
 * access URLs under the {@code /admin/*} path.
 *
 * <p>
 * If a user attempts to access an admin URL without the necessary permissions,
 * they
 * will be redirected to an "Access Denied" page. If there is no user session,
 * the
 * user will be redirected to the login page.
 * </p>
 */
@WebFilter("/admin/*")
public class AdminFilter implements Filter {

    /**
     * Filters incoming requests to verify user roles and session status.
     *
     * <p>
     * This method checks if there is an active session and if the user's role is
     * ADMIN. If the user is authorized, the request proceeds to the next filter or
     * target resource. If the user is unauthorized or if there is no session, the
     * user will be redirected appropriately.
     * </p>
     *
     * @param request  the {@code ServletRequest} object that contains the request
     *                 the
     *                 client made to the filter
     * @param response the {@code ServletResponse} object that contains the response
     *                 the
     *                 filter returns to the client
     * @param chain    the {@code FilterChain} used to invoke the next filter or
     *                 resource
     *                 in the chain
     * @throws IOException      if an input or output error occurs while handling
     *                          the request
     * @throws ServletException if an error occurs during the filtering process
     */
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        HttpSession session = httpRequest.getSession(false);

        if (session != null && session.getAttribute("userRole") != null) {
            UserRole userRole = (UserRole) session.getAttribute("userRole");

            if (userRole == UserRole.ADMIN) {
                chain.doFilter(request, response);
            } else {
                httpResponse.sendRedirect(httpRequest.getContextPath() + "/accessdenied.jsp");
            }
        } else {
            // If no session, redirect to login page
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/login.jsp");
        }
    }
}
