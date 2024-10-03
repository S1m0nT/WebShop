package com.webshop.controller.servlets;

import com.webshop.model.user.UserDAO;
import com.webshop.model.user.UserService;
import com.webshop.model.user.UserServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private UserService userService;

    @Override
    public void init() throws ServletException {
        UserDAO userDAO = new UserDAO();
        userService = new UserServiceImpl(userDAO);
    }

    @Override
    protected void doPost( HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try {
            userService.addUser(username, password);
            response.sendRedirect("home.jsp");
        } catch ( SQLException e) {
            response.sendRedirect("register.jsp?error=1");
        }
    }
}
