package com.webshop.model.order;

import com.webshop.model.item.Item;
import com.webshop.model.item.ItemDAO;
import com.webshop.model.user.User;
import com.webshop.model.user.UserRole;
import com.webshop.model.utils.DatabaseConnection;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.*;
import java.time.Instant;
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

    public boolean insertOrder(Order order) throws SQLException {
        String insertOrderSQL = "INSERT INTO PurchaseOrder(user_id, total_price) VALUES(?, ?)";
        String insertOrderItemSQL = "INSERT INTO OrderItem(order_id, item_id, quantity) VALUES(?, ?, ?)";

        try (Connection conn = dbConnection.connect();
                PreparedStatement orderStmt = conn.prepareStatement(insertOrderSQL, Statement.RETURN_GENERATED_KEYS)) {

            conn.setAutoCommit(false);

            orderStmt.setInt(1, order.getUserId());
            orderStmt.setDouble(2, order.getTotalPrice());
            orderStmt.executeUpdate();

            ResultSet generatedKeys = orderStmt.getGeneratedKeys();
            if (generatedKeys.next()) {
                int orderId = generatedKeys.getInt(1);

                try (PreparedStatement orderItemStmt = conn.prepareStatement(insertOrderItemSQL)) {

                    for (Item item : order.getItems()) {
                        orderItemStmt.setInt(1, orderId);
                        orderItemStmt.setInt(2, item.getId());
                        orderItemStmt.setInt(3, item.getStock());

                        if (orderItemStmt.executeUpdate() == 0) {
                            throw new SQLException("Failed to insert OrderItem");
                        }
                        updateStock(item, conn);
                    }

                    conn.commit();
                    System.out.println("Transaction complete");
                    return true;
                } catch (SQLException e) {
                    System.out.println("Error inserting into OrderItem table or updating stock: " + e.getMessage());
                    conn.rollback();
                    System.out.println("Transaction rolled back successfully");
                    return false;
                }
            } else {
                throw new SQLException("Failed to retrieve the order_id from PurchaseOrder.");
            }

        } catch (SQLException e) {
            System.out.println("Error inserting into PurchaseOrder table: " + e.getMessage());
            return false;
        }
    }

    private void updateStock(Item item, Connection conn) throws SQLException {
        String updateStockSQL = "UPDATE Item SET stock = stock - ? WHERE id = ?";

        try (PreparedStatement updateStmt = conn.prepareStatement(updateStockSQL)) {
            updateStmt.setInt(1, item.getStock());
            updateStmt.setInt(2, item.getId());

            int rowsAffected = updateStmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Stock updated successfully.");
            } else {
                System.out.println("Failed to update stock.");
            }
        }
    }

    public List<Order> getAllOrders() throws SQLException {
        return null;
    }

}
