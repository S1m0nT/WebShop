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

@WebServlet( "/users" )
@AllArgsConstructor
@NoArgsConstructor
public class UserServlet extends HttpServlet {

    private UserService userService;

    @Override
    public void init( ) throws ServletException {
        this.userService = new UserServiceImpl( new UserDAO(  ) );
    }

    @Override
    protected void doGet( HttpServletRequest request, HttpServletResponse response )
            throws ServletException, IOException {
        try {
            List< User > users = userService.getAllUsers( );
            request.setAttribute( "users", users );
            RequestDispatcher dispatcher = request.getRequestDispatcher( "users.jsp" );
            dispatcher.forward( request, response );

        } catch ( SQLException e ) {
            e.printStackTrace( );
            response.sendError( HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Database error: " + e.getMessage( ) );
        }
    }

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
