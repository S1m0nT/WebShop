package com.webshop.model.order;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;

import com.webshop.model.item.Item;
import com.webshop.model.item.ItemDTO;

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
    public List<OrderDTO> getAllOrders() throws SQLException {
        List<Order> ordersList = orderDAO.getAllOrders();
        List<OrderDTO> ordersListDTO = new ArrayList<>();
        for (Order i : ordersList) {
            ordersListDTO.add(orderDTOConverter(i));
        }
        return ordersListDTO;
    }

    /**
     * Adds a new order to the database.
     * 
     * @param order the {@link Order} object to be added.
     * @return true if the order was successfully added, false otherwise.
     * @throws SQLException if any SQL error occurs during the insertion process.
     */
    @Override
    public boolean addOrder(OrderDTO orderDTO) throws SQLException {
        Order order = orderConverter(orderDTO);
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

    private static Order orderConverter(OrderDTO orderDTO) {
        Order order = new Order(orderDTO.getId(),
                orderDTO.getUserId(),
                orderDTO.getTotalPrice(),
                orderDTO.getDate());

        List<Item> itemList = new ArrayList<>();
        List<ItemDTO> itemListDTO = orderDTO.getItems();
        for (ItemDTO i : itemListDTO) {
            itemList.add(new Item(i.getId(), i.getName(), i.getDescription(), i.getCategory(), i.getPrice(),
                    i.getStock()));
        }
        order.setItems(itemList);
        return order;
    }

    private static OrderDTO orderDTOConverter(Order order) {
        OrderDTO orderDTO = new OrderDTO(order.getId(),
                order.getUserId(),
                order.getTotalPrice(),
                order.getDate());

        List<ItemDTO> itemListDTO = new ArrayList<>();
        List<Item> itemList = order.getItems();
        for (Item i : itemList) {
            itemListDTO.add(new ItemDTO(i.getId(), i.getName(), i.getDescription(), i.getCategory(), i.getPrice(),
                    i.getStock()));
        }
        orderDTO.setItems(itemListDTO);
        return orderDTO;
    }
}
