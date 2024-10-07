package com.webshop.model.cart;

import com.webshop.model.item.ItemDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;
/**
 * The {@code Cart} class represents a shopping cart that holds items added by
 * the user.
 * It provides methods to manage items in the cart, including adding and
 * removing items,
 * and calculating the total price of the items in the cart.
 */
@Data
@AllArgsConstructor
public class Cart {
    private List< ItemDTO > items;

    /**
     * Constructs a new empty {@code Cart}.
     */
    public Cart() {
        items = new ArrayList<ItemDTO>();
    }

    /**
     * Calculates the total price of all items in the cart.
     * 
     * @return the total price of all items in the cart
     */
    public double getTotalPrice() {
        double totalPrice = 0;
        for (ItemDTO item : items) {
            totalPrice += item.getPrice() * item.getStock();
        }
        return totalPrice;
    }

    /**
     * Adds a new item to the cart.
     * If the item is already in the cart, its stock is increased by 1.
     * If the stock of the item reaches zero, it cannot be added to the cart.
     *
     * @param newItem the item to be added to the cart
     * @return {@code true} if the item was added successfully, {@code false}
     *         otherwise
     */
    public boolean addItemToCart(ItemDTO newItem) {
        if (newItem.getStock() == 0)
            return false;
        for (ItemDTO item : items) {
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

    /**
     * Removes all items from the cart.
     *
     * @return {@code true} if the items were removed successfully, {@code false}
     *         otherwise
     */
    public boolean removeAllItemsFromCart() {
        items = new ArrayList<ItemDTO>();
        return true;
    }

    /**
     * Removes an item from the cart.
     *
     * @param newItem the item to be removed from the cart
     * @return {@code true} if the item was removed successfully, {@code false}
     *         otherwise
     */
    public boolean removeItemFromCart(ItemDTO newItem) {
        return items.remove(newItem);
    }
}
