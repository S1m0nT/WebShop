package com.webshop.model.order;

import java.sql.SQLException;
import java.util.List;

public interface OrderService {

    List<Order> getAllOrders() throws SQLException;

    boolean addOrder(Order order) throws SQLException;

    Order getOrder(int orderId) throws SQLException;

    void deleteOrder(int orderId) throws SQLException;
}
