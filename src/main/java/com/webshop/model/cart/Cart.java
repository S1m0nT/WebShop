package com.webshop.model.cart;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import com.webshop.model.item.Item;

@Data
@AllArgsConstructor
public class Cart {
    private List<Item> items;

    public Cart() {
        items = new ArrayList<Item>();
    }

    public double getTotalPrice() {
        double totalPrice = 0;
        for (Item item : items) {
            totalPrice += item.getPrice() * item.getStock();
        }
        return totalPrice;
    }

    public boolean addItemToCart(Item newItem) {
        if (newItem.getStock() == 0)
            return false;
        for (Item item : items) {
            if (item.getId() == newItem.getId()) {
                if (item.getStock() + 1 > newItem.getStock())
                    return false;
                item.setStock(item.getStock() + 1);
                return true;
            }
        }
        newItem.setStock(1);
        items.add(newItem);
        items.sort(null);
        return true;
    }

    public boolean removeItemFromCart(Item newItem) {
        return items.remove(newItem);
    }
}