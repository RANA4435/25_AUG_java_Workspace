
package com.ecommerce.productrepository;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import com.ecommerce.model.Order;

public class OrderRepository {

    // Store orders using orderId as the key
    private Map<Integer, Order> orders = new HashMap<>();

    // Add order
    public void addOrder(Order order) {
        orders.put(order.getOrderId(), order);
    }

    // Find order by ID
    public Order findOrderById(int orderId) {
        return orders.get(orderId);
    }

    // Get all orders
    public Collection<Order> getAllOrders() {
        return orders.values();
    }

    // Find all orders of a particular customer
    public Collection<Order> findOrdersByCustomerId(int customerId) {

        Map<Integer, Order> customerOrders = new HashMap<>();

        for (Order order : orders.values()) {

            if (order.getCustomerId() == customerId) {
                customerOrders.put(order.getOrderId(), order);
            }
        }

        return customerOrders.values();
    }

    // Delete order
    public boolean deleteOrder(int orderId) {

        Order order = orders.remove(orderId);

        return order != null;
    }

    // Check whether order ID already exists
    public boolean existsById(int orderId) {
        return orders.containsKey(orderId);
    }

    // Update order status
    public boolean updateOrderStatus(int orderId, String newStatus) {

        Order order = orders.get(orderId);

        if (order != null) {
            order.setOrderStatus(newStatus);
            return true;
        }

        return false;
    }
}
