package com.webshop.model.order;

import com.webshop.model.item.Item;
import com.webshop.model.utils.DatabaseConnection;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
public class OrderDAO {

    private DatabaseConnection dbConnection = new DatabaseConnection();

    // Execute SQL file to create the table
    public void createTableFromSQLFile(String sqlFilePath) {
        StringBuilder sqlBuilder = new StringBuilder();

        try (BufferedReader br = new BufferedReader(new FileReader(sqlFilePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                sqlBuilder.append(line).append("\n");
            }
        } catch (IOException e) {
            System.out.println("Error reading SQL file: " + e.getMessage());
            return;
        }

        // Execute the SQL
        try (Connection conn = this.dbConnection.connect();
                Statement stmt = conn.createStatement()) {
            stmt.execute(sqlBuilder.toString());
            System.out.println("Table created or already exists.");
        } catch (SQLException e) {
            System.out.println("Error executing SQL: " + e.getMessage());
        }
    }

    // 2. Create a new order in the database
    public void insertOrder(Order order) {
        String insertOrderSQL = "INSERT INTO PurchaseOrder(user_id, total_price) VALUES(?, ?)";
        String insertOrderItemSQL = "INSERT INTO OrderItem(order_id, item_id, quantity) VALUES(?, ?, ?)";

        try (Connection conn = dbConnection.connect();
                PreparedStatement orderStmt = conn.prepareStatement(insertOrderSQL, Statement.RETURN_GENERATED_KEYS)) {

            // Insert into PurchaseOrder table
            orderStmt.setInt(1, order.getCustomer().getId()); // Set the user_id
            orderStmt.setDouble(2, order.getTotalPrice()); // Set the total_price
            orderStmt.executeUpdate();

            // Get the generated order_id
            ResultSet generatedKeys = orderStmt.getGeneratedKeys();
            if (generatedKeys.next()) {
                int orderId = generatedKeys.getInt(1); // This is the generated order_id

                // Insert each item into OrderItem table
                try (PreparedStatement orderItemStmt = conn.prepareStatement(insertOrderItemSQL)) {
                    for (Item item : order.getItems()) {
                        orderItemStmt.setInt(1, orderId); // Set the order_id
                        orderItemStmt.setInt(2, item.getId()); // Set the item_id
                        orderItemStmt.setString(3, item.getName());
                        orderItemStmt.setInt(4, item.getStock());// Set the quantity
                        orderItemStmt.executeUpdate();
                    }
                } catch (SQLException e) {
                    System.out.println("Error inserting into OrderItem table: " + e.getMessage());
                }
            }

        } catch (SQLException e) {
            System.out.println("Error inserting into PurchaseOrder table: " + e.getMessage());
        }
    }

}
