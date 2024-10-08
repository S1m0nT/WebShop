package com.webshop.model.order;

import com.webshop.model.item.ItemDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderDTO {
    private int id;
    private List<ItemDTO> items;
    private double totalPrice;
    private Instant date;
    private int userId;

    /**
     * Constructor for retrieving an existing order from the view.
     * 
     * @param orderId    The unique identifier of the order.
     * @param userId     The ID of the user who placed the order.
     * @param totalPrice The total price of the order.
     * @param orderDate  The date and time when the order was placed.
     */
    public OrderDTO(int orderId, int userId, double totalPrice, Instant orderDate) {
        this.id = orderId;
        this.userId = userId;
        this.totalPrice = totalPrice;
        this.date = orderDate;
    }

    public OrderDTO(int userId, double totalPrice, List<ItemDTO> items) {
        this.userId = userId;
        this.totalPrice = totalPrice;
        this.items = items;
    }
}
