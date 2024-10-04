package com.webshop.controller.servlets.admin;

import com.webshop.model.user.User;
import com.webshop.model.user.UserService;
import com.webshop.model.user.UserServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/admin/manageUsers")
public class AdminManageUserServlet extends HttpServlet {

    private UserService userService = new UserServiceImpl();

    @Override
    protected void doGet( HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            List< User > users = userService.getAllUsers();
            request.setAttribute("users", users);
            request.getRequestDispatcher("/adminManageUsers.jsp").forward(request, response);
        } catch ( SQLException e) {
            throw new ServletException(e);
        }


    }
}
