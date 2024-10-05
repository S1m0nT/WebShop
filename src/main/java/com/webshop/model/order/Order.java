package com.webshop.model.order;

import java.time.Instant;
import java.util.List;

import com.webshop.model.item.Item;
import com.webshop.model.user.User;

import lombok.Data;

@Data
public class Order implements Comparable<Order> {
    private int id;
    private List<Item> items;
    private double totalPrice;
    Instant date;
    int userId;

    public Order(int userId, double totalPrice, List<Item> items) {
        this.userId = userId;
        this.totalPrice = totalPrice;
        this.items = items;
        this.date = Instant.now();
    }

    @Override
    public int compareTo(Order other) {
        return this.date.compareTo(other.date);
    }
}