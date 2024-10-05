//package com.webshop.model.item;
//
//import com.webshop.model.utils.DatabaseConnection;
//import java.io.File;
//import java.util.List;
//
///**
// * Test class to see the functionality of the database
// */
//public class TestItemDAO {
//    private final DatabaseConnection dbConnection;
//
//    public TestItemDAO() {
//        this.dbConnection = new DatabaseConnection();
//    }
//
//    public static void main(String[] args) {
//        TestItemDAO testItemDAO = new TestItemDAO();
//        testItemDAO.runTests();
//    }
//
//    public void runTests() {
//        ItemDAO itemDAO = new ItemDAO(dbConnection);
//
//        // 1. Load and execute the SQL file to create the table
//        String sqlFilePath = "src/main/webapp/WEB-INF/database/schema.sql";
//        itemDAO.createTableFromSQLFile(sqlFilePath);
//
//        // 2. Insert an Item
//        Item newItem = new Item(0, "Laptop", "Gaming Laptop", 1500, 10);
//        itemDAO.insertItem(newItem);
//        System.out.println("Item inserted!");
//
//        // 3. Retrieve all Items
//        List<Item> items = itemDAO.getAllItems();
//        System.out.println("All items in the database:");
//        for (Item item : items) {
//            System.out.println(item);
//        }
//
//        // 4. Retrieve a specific Item by ID
//        Item retrievedItem = itemDAO.getItemById(1); // Assuming the ID of the first item is 1
//        if (retrievedItem != null) {
//            System.out.println("Retrieved item by ID:");
//            System.out.println(retrievedItem);
//        }
//
//        // 5. Update an Item
//        if (retrievedItem != null) {
//            retrievedItem.setPrice(1400); // Changing the price of the item
//            itemDAO.updateItem(retrievedItem);
//            System.out.println("Updated item price to 1400.");
//        }
//
//        /*
//         * 6. Delete an Item by ID
//         * itemDAO.deleteItem(1); // Assuming the ID of the first item is 1
//         * System.out.println("Item with ID 1 deleted.");
//         */
//
//        // Verify Deletion
//        items = itemDAO.getAllItems();
//        System.out.println("All items after deletion:");
//        for (Item item : items) {
//            System.out.println(item);
//        }
//    }
//}