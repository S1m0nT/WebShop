package com.webshop.model.item;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Item implements Comparable<Item> {
    private int id;
    private String name;
    private String description;
    private double price;
    private int stock;

    @Override
    public int compareTo(Item other) {
        return Double.compare(other.price, this.price);
    }
}
