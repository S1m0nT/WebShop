package com.webshop.controller.servlets;

import com.webshop.model.user.User;
import com.webshop.model.user.UserDAO;
import com.webshop.model.utils.DatabaseConnection;  // Importera DatabaseConnection
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;
import java.sql.Connection;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // Skapa en instans av DatabaseConnection
        DatabaseConnection databaseConnection = new DatabaseConnection();
        Connection conn = null;
        try {
            // Anslut till databasen
            conn = databaseConnection.connect();
            UserDAO userDAO = new UserDAO(conn);
            User user = userDAO.getUserByUsername(username);

            if (user != null && user.getPasswordHash().equals(password)) {
                // Spara användaren i sessionen
                HttpSession session = request.getSession();
                session.setAttribute("user", user);

                // Redirect if needed (could be nice to have)
                //response.sendRedirect("home.jsp");
            } else {
                // Felmeddelande vid misslyckad inloggning
                response.sendRedirect("login.jsp?error=1");
            }
        } finally {
            // Stäng databasanslutningen
            databaseConnection.disconnect();
        }
    }
}
