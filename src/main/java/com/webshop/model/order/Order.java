package com.webshop.model.order;

import java.time.Instant;
import java.util.List;

import com.webshop.model.item.Item;
import com.webshop.model.user.User;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Order implements Comparable<Order> {
    private int id;
    private List<Item> items;
    private double totalPrice;
    private Instant date;
    private int userId;

    public Order(int userId, double totalPrice, List<Item> items) {
        this.userId = userId;
        this.totalPrice = totalPrice;
        this.items = items;
        this.date = Instant.now();
    }

    public Order(int orderId, int userId, double totalPrice, Instant orderDate) {
        this.id = orderId;
        this.userId = userId;
        this.totalPrice = totalPrice;
        this.date = orderDate;
    }

    @Override
    public int compareTo(Order other) {
        return this.date.compareTo(other.date);
    }
}