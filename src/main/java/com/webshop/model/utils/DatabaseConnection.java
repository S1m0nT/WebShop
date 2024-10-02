package com.webshop.model.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static String url = "jdbc:sqlite:database/webshop.db";
    private Connection conn;

    public Connection connect( ) {
        this.conn = null;

        try{
            this.conn = DriverManager.getConnection( url );
            System.out.println("Successfully logged in" );
        } catch ( SQLException e ) {
            System.out.println(e.getMessage() );
        }

        return conn;
    }

    public void disconnect( ){
        try {
            if(this.conn != null && !this.conn.isClosed()){
                this.conn.close();
                System.out.println("Connection is closed." );
            }
        } catch ( SQLException e ) {
            System.out.println(e.getMessage() );
        }
    }
}
