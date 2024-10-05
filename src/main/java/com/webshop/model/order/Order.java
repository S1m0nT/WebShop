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
    Instant date;
    User customer;

    @Override
    public int compareTo(Order other) {
        return this.date.compareTo(other.date);
    }
}