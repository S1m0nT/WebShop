package com.webshop.model.item;

import java.sql.SQLException;
import java.util.List;

/**
 * The {@code ItemService} interface provides a contract for item-related
 * operations.
 * It defines methods for retrieving, adding, and updating items in a system.
 */
public interface ItemService {

    /**
     * Retrieves a list of all items.
     *
     * @return a list of all items
     * @throws SQLException if a database access error occurs
     */
    List<ItemDTO> getAllItems() throws SQLException;

    /**
     * Adds a new item to the system.
     *
     * @param item the item to be added
     * @throws SQLException if a database access error occurs
     */
    void addItem(ItemDTO item) throws SQLException;

    /**
     * Retrieves a specific item by its ID.
     *
     * @param itemId the ID of the item to retrieve
     * @return the item with the specified ID, or {@code null} if not found
     * @throws SQLException if a database access error occurs
     */
    ItemDTO getItem(int itemId) throws SQLException;

    /**
     * Updates an existing item in the system.
     *
     * @param item the item with updated information
     * @return the updated item
     * @throws SQLException if a database access error occurs
     */
    ItemDTO updateItem(ItemDTO item) throws SQLException;
}
