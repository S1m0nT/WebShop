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
        String insertOrderSQL = "INSERT INTO PurchaseOrder(user_id, total_price, date_column) VALUES(?, ?, ?)";
        String insertOrderItemSQL = "INSERT INTO OrderItem(order_id, item_id, quantity) VALUES(?, ?, ?)";

        try (Connection conn = dbConnection.connect();
                PreparedStatement orderStmt = conn.prepareStatement(insertOrderSQL, Statement.RETURN_GENERATED_KEYS)) {

            conn.setAutoCommit(false);

            orderStmt.setInt(1, order.getUserId());
            orderStmt.setDouble(2, order.getTotalPrice());
            orderStmt.setString(3, (order.getDate().toString()));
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
        String sql = "SELECT * FROM PurchaseOrder";
        List<Order> orderList = new ArrayList<>();

        try (Connection conn = dbConnection.connect();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            // Loop through the result set and create order objects
            while (rs.next()) {
                int orderId = rs.getInt("order_id");

                // Create an Order object
                Order order = new Order(
                        orderId,
                        rs.getInt("user_id"),
                        rs.getDouble("total_price"),
                        Instant.parse(rs.getString("date_column")));

                // Fetch items associated with this order
                List<Item> items = getOrderItems(conn, orderId);
                order.setItems(items);

                // Add the order to the order list
                orderList.add(order);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return orderList;
    }

    private List<Item> getOrderItems(Connection conn, int orderId) throws SQLException {
        String itemSql = "SELECT * FROM OrderItem WHERE order_id = ?";
        List<Item> itemList = new ArrayList<>();

        try (PreparedStatement pstmt = conn.prepareStatement(itemSql)) {
            pstmt.setInt(1, orderId);
            ResultSet itemRs = pstmt.executeQuery();

            // Loop through the result set and create item objects
            while (itemRs.next()) {
                Item item = new Item(
                        itemRs.getInt("item_id"),
                        itemRs.getString("item_name"),
                        itemRs.getInt("quantity"));
                itemList.add(item);
            }
        }
        return itemList;
    }

    public void deleteOrder(int orderId) {
        String sql = "DELETE FROM PurchaseOrder WHERE order_id = ?";

        try (Connection conn = dbConnection.connect();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, orderId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

}
