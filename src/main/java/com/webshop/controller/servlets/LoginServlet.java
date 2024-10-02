package com.webshop.controller.servlets;

import com.webshop.model.user.User;
import com.webshop.model.user.UserDAO;
import com.webshop.model.utils.DatabaseConnection; // Importera DatabaseConnection
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;

@WebServlet( "/login" )
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost( HttpServletRequest request, HttpServletResponse response )
            throws ServletException, IOException {
        String username = request.getParameter( "username" );
        String password = request.getParameter( "password" );

        DatabaseConnection databaseConnection = new DatabaseConnection( );
        try {
            UserDAO userDAO = new UserDAO( databaseConnection );
            User user = userDAO.getUserByUsername( username );

            if ( user != null && user.getPasswordHash( ).equals( password ) ) {
                // Save session
                HttpSession session = request.getSession( );
                session.setAttribute( "user", user );

                // Redirect if needed (could be nice to have)
                response.sendRedirect( "home.jsp" );
            } else {
                response.sendRedirect( "login.jsp?error=1" );
            }
        } finally {
            databaseConnection.disconnect( );
        }
    }
}
