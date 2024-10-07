package com.webshop.model.item;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ItemDTO implements Comparable<ItemDTO> {

    private int id;
    private String name;
    private String description;
    private String category;
    private double price;
    private int stock;

    public ItemDTO( String name, String description, String category, double price, int stock ) {
        this.name = name;
        this.description = description;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }

    public ItemDTO(int itemId, String name, int quantity) {
        this.id = itemId;
        this.name = name;
        this.stock = quantity;
    }

    @Override
    public int compareTo(ItemDTO other) {
        return Double.compare(other.price, this.price);
    }
}
