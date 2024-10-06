package com.webshop.model.order;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.sql.SQLException;
import java.util.List;

/**
 * Implementation of the {@link OrderService} interface for managing orders in
 * the web shop.
 * This class interacts with the {@link OrderDAO} to perform CRUD operations on
 * orders.
 */
@AllArgsConstructor
@NoArgsConstructor
public class OrderServiceImpl implements OrderService {

    private OrderDAO orderDAO = new OrderDAO();

    /**
     * Retrieves a list of all orders from the database.
     * 
     * @return a list of {@link Order} objects representing all orders.
     * @throws SQLException if any SQL error occurs during the retrieval process.
     */
    @Override
    public List<Order> getAllOrders() throws SQLException {
        return orderDAO.getAllOrders();
    }

    /**
     * Adds a new order to the database.
     * 
     * @param order the {@link Order} object to be added.
     * @return true if the order was successfully added, false otherwise.
     * @throws SQLException if any SQL error occurs during the insertion process.
     */
    @Override
    public boolean addOrder(Order order) throws SQLException {
        return orderDAO.insertOrder(order);
    }

    /**
     * Deletes a specific order by its ID from the database.
     * 
     * @param orderId the ID of the order to be deleted.
     * @throws SQLException if any SQL error occurs during the deletion process.
     */
    @Override
    public void deleteOrder(int orderId) throws SQLException {
        orderDAO.deleteOrder(orderId);
    }
}
