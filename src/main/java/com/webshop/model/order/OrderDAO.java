package com.webshop.model.order;

import com.webshop.model.item.Item;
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

/**
 * Data Access Object (DAO) class for managing the interactions with the
 * 'PurchaseOrder' table
 * in the database. This class is responsible for inserting, retrieving,
 * updating, and deleting
 * order data from the database.
 */
@AllArgsConstructor
@NoArgsConstructor
public class OrderDAO {

    /**
     * Connection to the database used for executing SQL queries.
     */
    private DatabaseConnection dbConnection = new DatabaseConnection();

    /**
     * Reads and executes an SQL script from a file to create the 'PurchaseOrder'
     * table in the database.
     * 
     * @param sqlFilePath the path to the SQL file that contains the SQL commands to
     *                    create the table.
     */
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

        // Execute the SQL commands to create the table
        try (Connection conn = this.dbConnection.connect();
                Statement stmt = conn.createStatement()) {
            stmt.execute(sqlBuilder.toString());
            System.out.println("Table created or already exists.");
        } catch (SQLException e) {
            System.out.println("Error executing SQL: " + e.getMessage());
        }
    }

    /**
     * Inserts a new order and its associated items into the 'PurchaseOrder' and
     * 'OrderItem' tables.
     * 
     * @param order the order to be inserted into the database.
     * @return true if the order was successfully inserted, false otherwise.
     * @throws SQLException if any SQL error occurs during the transaction.
     */
    public boolean insertOrder(Order order) throws SQLException {
        String insertOrderSQL = "INSERT INTO PurchaseOrder(user_id, total_price, date_column) VALUES(?, ?, ?)";
        String insertOrderItemSQL = "INSERT INTO OrderItem(order_id, item_id, quantity) VALUES(?, ?, ?)";

        try (Connection conn = dbConnection.connect();
                PreparedStatement orderStmt = conn.prepareStatement(insertOrderSQL, Statement.RETURN_GENERATED_KEYS)) {

            conn.setAutoCommit(false); // Start transaction

            orderStmt.setInt(1, order.getUserId());
            orderStmt.setDouble(2, order.getTotalPrice());
            orderStmt.setString(3, (order.getDate().toString())); // Use ISO 8601 format for date
            orderStmt.executeUpdate();

            ResultSet generatedKeys = orderStmt.getGeneratedKeys();
            if (generatedKeys.next()) {
                int orderId = generatedKeys.getInt(1);

                try (PreparedStatement orderItemStmt = conn.prepareStatement(insertOrderItemSQL)) {
                    // Insert each item in the order
                    for (Item item : order.getItems()) {
                        orderItemStmt.setInt(1, orderId);
                        orderItemStmt.setInt(2, item.getId());
                        orderItemStmt.setInt(3, item.getStock());

                        if (orderItemStmt.executeUpdate() == 0) {
                            throw new SQLException("Failed to insert OrderItem");
                        }
                        updateStock(item, conn); // Update the stock for each item
                    }

                    conn.commit(); // Commit transaction
                    System.out.println("Transaction complete");
                    return true;
                } catch (SQLException e) {
                    System.out.println("Error inserting into OrderItem table or updating stock: " + e.getMessage());
                    conn.rollback(); // Rollback on failure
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

    /**
     * Updates the stock of an item in the 'Item' table after an order has been
     * placed.
     * 
     * @param item the item whose stock is to be updated.
     * @param conn the database connection used for executing the update query.
     * @throws SQLException if any SQL error occurs while updating the stock.
     */
    private void updateStock(Item item, Connection conn) throws SQLException {
        String updateStockSQL = "UPDATE Item SET stock = stock - ? WHERE id = ?";

        try (PreparedStatement updateStmt = conn.prepareStatement(updateStockSQL)) {
            updateStmt.setInt(1, item.getStock()); // Reduce stock by the quantity ordered
            updateStmt.setInt(2, item.getId());

            int rowsAffected = updateStmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Stock updated successfully.");
            } else {
                System.out.println("Failed to update stock.");
            }
        }
    }

    /**
     * Retrieves all orders from the 'PurchaseOrder' table.
     * 
     * @return a list of all orders found in the database.
     * @throws SQLException if any SQL error occurs during the retrieval.
     */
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
                        Instant.parse(rs.getString("date_column"))); // Parse date string to Instant

                // Fetch items associated with this order
                List<Item> items = getOrderItems(conn, orderId);
                order.setItems(items); // Set items for the order

                // Add the order to the order list
                orderList.add(order);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return orderList;
    }

    /**
     * Retrieves the items associated with a specific order from the 'OrderItem'
     * table.
     * 
     * @param conn    the database connection used for executing the query.
     * @param orderId the ID of the order whose items are to be retrieved.
     * @return a list of items associated with the given order.
     * @throws SQLException if any SQL error occurs during the retrieval.
     */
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

    /**
     * Deletes an order from the 'PurchaseOrder' table based on the given order ID.
     * 
     * @param orderId the ID of the order to be deleted.
     */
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
