package com.webshop.model.order;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.sql.SQLException;
import java.util.List;

import com.webshop.model.item.Item;

@AllArgsConstructor
@NoArgsConstructor
public class OrderServiceImpl implements OrderService {

    private OrderDAO orderDAO = new OrderDAO();

    @Override
    public List<Order> getAllOrders() throws SQLException {
        // return orderDAO.getAllOrders();
        return null;
    }

    @Override
    public void addOrder(Order order) throws SQLException {
        orderDAO.insertOrder(order);

    }

    @Override
    public Order getOrder(int orderId) throws SQLException {
        // return OrderDAO.getOrderById(orderId);
        return null;
    }

    @Override
    public Order updateOrder(Order order) throws SQLException {
        // return orderDAO.updateOrder(order);
        return null;
    }

}
