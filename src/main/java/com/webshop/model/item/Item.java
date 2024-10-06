package com.webshop.model.item;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * The {@code Item} class represents an item in the webshop.
 * It contains attributes such as id, name, description, price, and stock.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Item implements Comparable<Item> {
    private int id;
    private String name;
    private String description;
    private String category;
    private double price;
    private int stock;

    public Item(String name, String description, String category, double price, int stock) {
        this.name = name;
        this.description = description;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }

    public Item(int itemId, String name, int quantity) {
        this.id = itemId;
        this.name = name;
        this.stock = quantity;
    }

    /**
     * Compares this item with another item based on their prices.
     * The comparison is done in descending order, meaning that higher priced items
     * are considered "less than" lower priced items.
     *
     * @param other the other item to be compared
     * @return a negative integer, zero, or a positive integer as this item is less
     *         than, equal to, or greater than the specified item
     */
    @Override
    public int compareTo(Item other) {
        return Double.compare(other.price, this.price);
    }
}
