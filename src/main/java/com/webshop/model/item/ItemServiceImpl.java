package com.webshop.model.item;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.sql.SQLException;
import java.util.ArrayList;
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
    private ItemDTO itemDTO = new ItemDTO();

    /**
     * Retrieves a list of all items from the data source.
     *
     * @return a list of all items
     * @throws SQLException if a database access error occurs
     */
    @Override
    public List<ItemDTO> getAllItems() throws SQLException {
        List<Item> itemList = itemDAO.getAllItems();
        List<ItemDTO> itemListDTO = new ArrayList<>();

        for (Item i : itemList) {
            itemListDTO.add(new ItemDTO(i.getId(), i.getName(), i.getDescription(), i.getCategory(), i.getPrice(),
                    i.getStock()));
        }
        return itemListDTO;
    }

    /**
     * Adds a new item to the data source.
     *
     * @param itemDTO the item to be added
     * @throws SQLException if a database access error occurs
     */
    @Override
    public void addItem(ItemDTO itemDTO) throws SQLException {
        Item item = itemConverter(itemDTO);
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
    public ItemDTO getItem(int itemId) throws SQLException {
        Item item = itemDAO.getItemById(itemId);

        return new ItemDTO(item.getId(),
                item.getName(),
                item.getDescription(),
                item.getCategory(),
                item.getPrice(),
                item.getStock());
    }

    /**
     * Updates an existing item in the data source.
     *
     * @param itemDTO the item with updated information
     * @return the updated item
     * @throws SQLException if a database access error occurs
     */
    @Override
    public ItemDTO updateItem(ItemDTO itemDTO) throws SQLException {
        Item item = itemConverter(itemDTO);

        Item updatedItem = itemDAO.updateItem(item);
        return new ItemDTO(updatedItem.getId(),
                updatedItem.getName(),
                updatedItem.getDescription(),
                updatedItem.getCategory(),
                updatedItem.getPrice(),
                updatedItem.getStock());
    }

    private static Item itemConverter(ItemDTO itemDTO) {
        Item item = new Item(itemDTO.getId(),
                itemDTO.getName(),
                itemDTO.getDescription(),
                itemDTO.getCategory(),
                itemDTO.getPrice(),
                itemDTO.getStock());
        return item;
    }
}
