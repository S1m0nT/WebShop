package com.webshop.controller.servlets;

import com.webshop.model.user.*;
import com.webshop.model.utils.DatabaseConnection;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.sql.Connection;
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
    protected void doPost( HttpServletRequest request, HttpServletResponse response )
            throws ServletException, IOException {
        try {
            String username = request.getParameter( "username" );
            String passwordHash = request.getParameter( "passwordHash" );
            UserRole userRole = UserRole.valueOf( request.getParameter( "role" ) );

            User newUser = new User( 0, username, passwordHash, userRole );
            userService.addUser( newUser );
            response.sendRedirect( "users" );

        } catch ( SQLException e ) {
            throw new ServletException( "Database error: " + e.getMessage( ), e );
        }
    }

}
