package com.webshop.model.order;

import java.sql.SQLException;
import java.util.List;

public interface OrderService {

    List<Order> getAllOrders() throws SQLException;

    void addOrder(Order order) throws SQLException;

    Order getOrder(int orderId) throws SQLException;

    Order updateOrder(Order order) throws SQLException;
}
