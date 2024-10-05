package com.webshop.controller.servlets.staff;

import com.webshop.model.user.UserRole;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * The {@code StaffFilter} class is a servlet filter that restricts access to
 * resources under the "/staff/*" URL pattern. It ensures that only users with
 * the roles {@code ADMIN} or {@code STOREMAN} are permitted access to
 * staff-specific
 * resources. If a user without the proper role tries to access a protected
 * resource,
 * they are redirected to an access denied page or the login page if no session
 * is found.
 *
 * <p>
 * This filter is triggered for all requests to URLs matching "/staff/*". It
 * checks
 * the current user's session for their role and grants access based on their
 * role.
 * </p>
 */
@WebFilter("/staff/*")
public class StaffFilter implements Filter {

    /**
     * Initializes the filter. This method is called by the servlet container
     * during filter initialization. Override this method to include custom
     * initialization code if necessary.
     *
     * @param filterConfig the {@code FilterConfig} object that contains
     *                     configuration
     *                     information for this filter
     * @throws ServletException if an error occurs during initialization
     */
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
    }

    /**
     * Filters incoming requests to ensure that only users with {@code ADMIN}
     * or {@code STOREMAN} roles can access URLs under the "/staff/*" path.
     * If the user's role does not match, they are redirected to an access denied
     * page or a login page if no session exists.
     *
     * @param servletRequest  the {@code ServletRequest} object that contains the
     *                        request
     *                        the client made to the servlet
     * @param servletResponse the {@code ServletResponse} object that contains the
     *                        response
     *                        the servlet returns to the client
     * @param filterChain     the {@code FilterChain} object that allows the request
     *                        to
     *                        pass through to the next filter or servlet
     * @throws IOException      if an input or output error occurs while the filter
     *                          is processing
     * @throws ServletException if the request could not be handled
     */
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain)
            throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) servletRequest;
        HttpServletResponse httpResponse = (HttpServletResponse) servletResponse;

        HttpSession session = httpRequest.getSession(false);

        if (session != null && session.getAttribute("userRole") != null) {
            UserRole userRole = (UserRole) session.getAttribute("userRole");

            if (userRole == UserRole.ADMIN || userRole == UserRole.STOREMAN) {
                // Proceed with the request if the user has a valid role
                filterChain.doFilter(servletRequest, servletResponse);
            } else {
                // Redirect unauthorized users to an "Access Denied" page
                httpResponse.sendRedirect(httpRequest.getContextPath() + "/accessdenied.jsp");
            }
        } else {
            // If no session or role, redirect to the login page
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/login.jsp");
        }
    }

    /**
     * Cleans up resources when the filter is destroyed. Override this method to
     * release
     * any resources the filter may be holding.
     */
    @Override
    public void destroy() {
        Filter.super.destroy();
    }
}
