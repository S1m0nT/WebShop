package com.webshop.controller.servlets.staff;

import com.webshop.model.user.UserRole;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebFilter("/staff/*")
public class StaffFilter implements Filter {
    @Override
    public void init( FilterConfig filterConfig ) throws ServletException {
        Filter.super.init( filterConfig );
    }

    @Override
    public void doFilter( ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain ) throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) servletRequest;
        HttpServletResponse httpResponse = (HttpServletResponse) servletResponse;

        HttpSession session = httpRequest.getSession(false);

        if (session != null && session.getAttribute("userRole") != null) {
            UserRole userRole = ( UserRole ) session.getAttribute("userRole");

            if (userRole == UserRole.ADMIN || userRole == UserRole.STOREMAN) {
                filterChain.doFilter(servletRequest, servletResponse);
            } else {
                httpResponse.sendRedirect(httpRequest.getContextPath() + "/accessdenied.jsp");
            }
        } else {
            // If no session, redirect to login page
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/login.jsp");
        }
    }

    @Override
    public void destroy( ) {
        Filter.super.destroy( );
    }
}
