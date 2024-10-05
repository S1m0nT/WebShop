package com.webshop.controller.servlets.admin;

import com.webshop.model.user.UserRole;
import com.webshop.model.user.UserService;
import com.webshop.model.user.UserServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/admin/updateUserRole")
public class AdminUpdateUserServlet extends HttpServlet {

    private UserService userService = new UserServiceImpl();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String roleParam = request.getParameter("role");

        try {
            UserRole newRole = UserRole.valueOf(roleParam);
            userService.changeUserRole(username, newRole);

            response.sendRedirect("manageUsers");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
