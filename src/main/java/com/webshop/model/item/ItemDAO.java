package com.webshop.model.item;

import com.webshop.model.utils.DatabaseConnection;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * The {@code ItemDAO} class provides methods to interact with the Item
 * database.
 * It allows for CRUD operations on items, including creating tables, inserting,
 * updating, deleting, and retrieving item data.
 */
@AllArgsConstructor
@NoArgsConstructor
public class ItemDAO {

    private DatabaseConnection dbConnection = new DatabaseConnection();

    /**
     * Executes SQL file to create the item table if it does not already exist.
     *
     * @param sqlFilePath the path to the SQL file containing the table creation
     *                    statement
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

        // Execute the SQL
        try (Connection conn = this.dbConnection.connect();
                Statement stmt = conn.createStatement()) {
            stmt.execute(sqlBuilder.toString());
            System.out.println("Table created or already exists.");
        } catch (SQLException e) {
            System.out.println("Error executing SQL: " + e.getMessage());
        }
    }

    /**
     * Inserts a new item into the database.
     *
     * @param item the item to be inserted
     */
    public void insertItem(Item item) {
        String sql = "INSERT INTO Item(name, description, category, price, stock) VALUES(?, ?, ?, ?,?)";

        try (Connection conn = dbConnection.connect();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, item.getName());
            pstmt.setString(2, item.getDescription());
            pstmt.setString( 3,item.getCategory() );
            pstmt.setDouble(4, item.getPrice());
            pstmt.setInt(5, item.getStock());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Retrieves all items from the database.
     *
     * @return a list of items
     */
    public List<Item> getAllItems() {
        String sql = "SELECT * FROM Item";
        List<Item> itemList = new ArrayList<>();

        try (Connection conn = dbConnection.connect();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            // Loop through the result set and create item objects
            while (rs.next()) {
                Item item = new Item(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getString( "category" ),
                        rs.getDouble("price"),
                        rs.getInt("stock"));
                itemList.add(item);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return itemList;
    }

    /**
     * Updates an existing item in the database.
     *
     * @param item the item with updated information
     * @return the updated item
     */
    public Item updateItem(Item item) {
        String sql = "UPDATE Item SET name = ?, description = ?, category = ?, price = ?, stock = ? WHERE id = ?";

        try (Connection conn = dbConnection.connect();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, item.getName());
            pstmt.setString(2, item.getDescription());
            pstmt.setString( 3,item.getCategory() );
            pstmt.setDouble(4, item.getPrice());
            pstmt.setInt(5, item.getStock());
            pstmt.setInt(6, item.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return item;
    }

    /**
     * Deletes an item from the database by its ID.
     *
     * @param id the ID of the item to be deleted
     */
    public void deleteItem(int id) {
        String sql = "DELETE FROM Item WHERE id = ?";

        try (Connection conn = dbConnection.connect();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Retrieves a single item from the database by its ID.
     *
     * @param id the ID of the item to retrieve
     * @return the item, or {@code null} if not found
     */
    public Item getItemById(int id) {
        String sql = "SELECT * FROM Item WHERE id = ?";
        Item item = null;

        try (Connection conn = dbConnection.connect();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            // Check if the result set contains a result
            if (rs.next()) {
                item = new Item(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getString( "category" ),
                        rs.getDouble("price"),
                        rs.getInt("stock"));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return item;
    }
}
