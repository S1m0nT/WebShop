package com.webshop.model.order;

import java.sql.SQLException;
import java.util.List;

/**
 * Service interface for managing orders in the web shop.
 * This interface defines methods for retrieving, adding, and deleting orders.
 */
public interface OrderService {

    /**
     * Retrieves a list of all orders from the database.
     * 
     * @return a list of {@link Order} objects representing all orders.
     * @throws SQLException if any SQL error occurs during the retrieval process.
     */
    List<OrderDTO> getAllOrders() throws SQLException;

    /**
     * Adds a new order to the database.
     * 
     * @param order the {@link Order} object to be added.
     * @return true if the order was successfully added, false otherwise.
     * @throws SQLException if any SQL error occurs during the insertion process.
     */
    boolean addOrder(OrderDTO orderDTO) throws SQLException;

    /**
     * Deletes a specific order by its ID from the database.
     * 
     * @param orderId the ID of the order to be deleted.
     * @throws SQLException if any SQL error occurs during the deletion process.
     */
    void deleteOrder(int orderId) throws SQLException;
}
