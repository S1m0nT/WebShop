package com.webshop.model.item;

import java.sql.SQLException;
import java.util.List;

public interface ItemService {

    List<Item> getAllItems() throws SQLException;

    void addItem(Item item) throws SQLException;

    Item getItem(int itemId) throws SQLException;

    Item updateItem(Item item) throws SQLException;
}