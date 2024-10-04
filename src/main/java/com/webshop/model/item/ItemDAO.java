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

@AllArgsConstructor
@NoArgsConstructor
public class ItemDAO {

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

    // 2. Create a new item in the database
    public void insertItem(Item item) {
        String sql = "INSERT INTO Item(name, description, price, stock) VALUES(?, ?, ?, ?)";

        try (Connection conn = dbConnection.connect( );
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, item.getName());
            pstmt.setString(2, item.getDescription());
            pstmt.setDouble(3, item.getPrice());
            pstmt.setInt(4, item.getStock());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // 3. Retrieve all items from the database
    public List<Item> getAllItems() {
        String sql = "SELECT * FROM Item";
        List<Item> itemList = new ArrayList<>();

        try (Connection conn = dbConnection.connect( );
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            // Loop through the result set and create item objects
            while (rs.next()) {
                Item item = new Item(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getInt("price"),
                        rs.getInt("stock"));
                itemList.add(item);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return itemList;
    }

    // 4. Update an existing item
    public Item updateItem( Item item) {
        String sql = "UPDATE Item SET name = ?, description = ?, price = ?, stock = ? WHERE id = ?";

        try (Connection conn = dbConnection.connect( );
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, item.getName());
            pstmt.setString(2, item.getDescription());
            pstmt.setDouble(3, item.getPrice());
            pstmt.setInt(4, item.getStock());
            pstmt.setInt(5, item.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return item;
    }

    // 5. Delete an item by ID
    public void deleteItem(int id) {
        String sql = "DELETE FROM Item WHERE id = ?";

        try (Connection conn = dbConnection.connect( );
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // 6. Get a single item by ID
    public Item getItemById(int id) {
        String sql = "SELECT * FROM Item WHERE id = ?";
        Item item = null;

        try (Connection conn = dbConnection.connect( );
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            // Check if the result set contains a result
            if (rs.next()) {
                item = new Item(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getInt("price"),
                        rs.getInt("stock"));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return item;
    }
}
