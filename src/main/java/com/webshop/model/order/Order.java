package com.webshop.model.order;

import java.time.Instant;
import java.util.List;

import com.webshop.model.item.Item;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Represents an order placed in the webshop.
 * Contains details such as the order ID, the items in the order, the total
 * price,
 * the order date, and the associated user ID.
 * 
 * This class implements {@link Comparable} to compare orders by their date.
 */
@Data
@AllArgsConstructor
public class Order implements Comparable<Order> {
    /**
     * The unique identifier for the order.
     */
    private int id;

    /**
     * The list of items included in the order.
     */
    private List<Item> items;

    /**
     * The total price of the order.
     */
    private double totalPrice;

    /**
     * The date and time when the order was placed.
     */
    private Instant date;

    /**
     * The unique identifier of the user who placed the order.
     */
    private int userId;

    /**
     * Constructor for creating a new order.
     * The date is automatically set to the current time.
     * 
     * @param userId     The ID of the user placing the order.
     * @param totalPrice The total price of the order.
     * @param items      The list of items in the order.
     */
    public Order(int userId, double totalPrice, List<Item> items) {
        this.userId = userId;
        this.totalPrice = totalPrice;
        this.items = items;
        this.date = Instant.now();
    }

    /**
     * Constructor for retrieving an existing order from the database.
     * 
     * @param orderId    The unique identifier of the order.
     * @param userId     The ID of the user who placed the order.
     * @param totalPrice The total price of the order.
     * @param orderDate  The date and time when the order was placed.
     */
    public Order(int orderId, int userId, double totalPrice, Instant orderDate) {
        this.id = orderId;
        this.userId = userId;
        this.totalPrice = totalPrice;
        this.date = orderDate;
    }

    /**
     * Compares two orders based on their date.
     * 
     * @param other The other order to compare to.
     * @return A negative integer, zero, or a positive integer as this order's date
     *         is earlier than, equal to, or later than the other order's date.
     */
    @Override
    public int compareTo(Order other) {
        return this.date.compareTo(other.date);
    }
}
