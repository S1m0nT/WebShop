package com.webshop.model.item;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.sql.SQLException;
import java.util.List;

/**
 * The {@code ItemServiceImpl} class provides the implementation of the
 * {@link ItemService} interface.
 * It serves as a service layer to interact with item data access operations.
 */
@AllArgsConstructor
@NoArgsConstructor
public class ItemServiceImpl implements ItemService {

    private ItemDAO itemDAO = new ItemDAO();

    /**
     * Retrieves a list of all items from the data source.
     *
     * @return a list of all items
     * @throws SQLException if a database access error occurs
     */
    @Override
    public List<Item> getAllItems() throws SQLException {
        return itemDAO.getAllItems();
    }

    /**
     * Adds a new item to the data source.
     *
     * @param item the item to be added
     * @throws SQLException if a database access error occurs
     */
    @Override
    public void addItem(Item item) throws SQLException {
        itemDAO.insertItem(item);
    }

    /**
     * Retrieves a specific item by its ID.
     *
     * @param itemId the ID of the item to retrieve
     * @return the item with the specified ID, or {@code null} if not found
     * @throws SQLException if a database access error occurs
     */
    @Override
    public Item getItem(int itemId) throws SQLException {
        return itemDAO.getItemById(itemId);
    }

    /**
     * Updates an existing item in the data source.
     *
     * @param item the item with updated information
     * @return the updated item
     * @throws SQLException if a database access error occurs
     */
    @Override
    public Item updateItem(Item item) throws SQLException {
        return itemDAO.updateItem(item);
    }
}
