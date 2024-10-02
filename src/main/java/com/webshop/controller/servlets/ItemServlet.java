package com.webshop.controller.servlets;

import com.webshop.model.item.Item;
import com.webshop.model.item.ItemDAO;
import com.webshop.model.item.ItemService;
import com.webshop.model.item.ItemServiceImpl;
import com.webshop.model.utils.DatabaseConnection;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet( "/items" )
@AllArgsConstructor
@NoArgsConstructor

public class ItemServlet extends HttpServlet {

    private ItemService itemService;
    private DatabaseConnection dbConn;


    @Override
    public void init( ) throws ServletException {
        this.dbConn = new DatabaseConnection();
        this.itemService = new ItemServiceImpl( new ItemDAO(dbConn ) );
    }

    @Override
    protected void doGet( HttpServletRequest request, HttpServletResponse response )
            throws ServletException, IOException {
        try {
            List< Item > items = itemService.getAllItems( );
            request.setAttribute( "items", items );
            RequestDispatcher dispatcher = request.getRequestDispatcher( "/home.jsp" );
            dispatcher.forward( request, response );

        } catch ( SQLException e ) {
            throw new ServletException( e );
        }
    }

    @Override
    protected void doPost( HttpServletRequest request, HttpServletResponse response )
            throws ServletException, IOException {
        try {
            int id = Integer.parseInt( request.getParameter( "id" ) );
            String name = request.getParameter( "name" );
            String description = request.getParameter( "description" );
            double price = Double.parseDouble( request.getParameter( "price" ) );
            int stock = Integer.parseInt( request.getParameter( "stock" ) );

            Item newItem = new Item( id, name, description, price, stock );
            itemService.addItem( newItem );

            response.sendRedirect( "items" );

        } catch ( SQLException e ) {
            throw new ServletException( "Database error: " + e.getMessage( ) );
        }
    }

}
