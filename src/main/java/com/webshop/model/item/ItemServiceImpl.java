package com.webshop.model.item;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.sql.*;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
public class ItemServiceImpl implements ItemService {

    private ItemDAO itemDAO = new ItemDAO(  );

    @Override
    public List<Item> getAllItems() throws SQLException {
        return itemDAO.getAllItems();
    }

    @Override
    public void addItem(Item item) throws SQLException {
        itemDAO.insertItem(item);

    }

}