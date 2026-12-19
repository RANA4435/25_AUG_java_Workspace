
package com.ecommerce.productservice;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.ecommerce.model.Order;
import com.ecommerce.model.Product;
import com.ecommerce.model.Customer;
import com.ecommerce.model.CartItem;

import com.ecommerce.productrepository.OrderRepository;
import com.ecommerce.productrepository.ProductRepository;
import com.ecommerce.productrepository.CustomerRepository;

import com.ecommerce.exception.InvalidInputException;
import com.ecommerce.exception.InsufficientStockException;
import com.ecommerce.exception.CustomerNotFoundException;
import com.ecommerce.exception.ProductNotFoundException;

public class OrderService {

    private OrderRepository orderRepository;
    private ProductRepository productRepository;
    private CustomerRepository customerRepository;

    // Constructor injection
    public OrderService(OrderRepository orderRepository,
                        ProductRepository productRepository,
                        CustomerRepository customerRepository) {

        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.customerRepository = customerRepository;
    }

    // 1. Place Order
    public Order placeOrder(int customerId, List<CartItem> cartItems) {

        Customer customer =
                customerRepository.findCustomerById(customerId);

        if (customer == null) {
            throw new CustomerNotFoundException(
                    "Customer not found with ID: " + customerId);
        }

        if (cartItems == null || cartItems.isEmpty()) {
            throw new InvalidInputException("Cart is empty");
        }

        // Validate products and calculate required quantities
        Map<Integer, Integer> requiredStock = new HashMap<>();

        for (CartItem item : cartItems) {

            if (item == null || item.getQuantity() <= 0) {
                throw new InvalidInputException("Invalid cart item quantity");
            }

            int productId = item.getProductId();

            int oldQuantity = requiredStock.getOrDefault(productId, 0);

            requiredStock.put(
                    productId,
                    oldQuantity + item.getQuantity());
        }

        // Check stock before reducing anything
        for (Map.Entry<Integer, Integer> entry : requiredStock.entrySet()) {

            Product product =
                    productRepository.findProductById(entry.getKey());

            if (product == null) {
                throw new ProductNotFoundException(
                        "Product not found with ID: " + entry.getKey());
            }

            if (product.getQuantity() < entry.getValue()) {
                throw new InsufficientStockException(
                        "Insufficient stock for: " + product.getProductName());
            }
        }

        // Reduce inventory after all checks pass
        for (Map.Entry<Integer, Integer> entry : requiredStock.entrySet()) {

            Product product =
                    productRepository.findProductById(entry.getKey());

            product.setQuantity(
                    product.getQuantity() - entry.getValue());
        }

        // Generate unique order ID
        int orderId = 1001;

        while (orderRepository.existsById(orderId)) {
            orderId++;
        }

        // Make a copy of cart items
        List<CartItem> orderItems = new ArrayList<>();

        for (CartItem item : cartItems) {

            CartItem copy = new CartItem(
                    item.getProductId(),
                    item.getProductName(),
                    item.getPrice(),
                    item.getQuantity()
            );

            orderItems.add(copy);
        }

        Order order = new Order(
                orderId,
                customerId,
                orderItems,
                "PLACED",
                LocalDateTime.now()
        );

        orderRepository.addOrder(order);

        return order;
    }

    // 2. Search Order By ID
    public Order searchOrderById(int orderId) {

        Order order = orderRepository.findOrderById(orderId);

        if (order == null) {
            throw new InvalidInputException(
                    "Order not found with ID: " + orderId);
        }

        return order;
    }

    // 3. View All Orders
    public void viewAllOrders() {

        Collection<Order> orders = orderRepository.getAllOrders();

        if (orders.isEmpty()) {
            System.out.println("No orders available.");
            return;
        }

        for (Order order : orders) {
            System.out.println(order);
        }
    }

    // 4. View Customer Orders
    public void viewCustomerOrders(int customerId) {

        if (customerRepository.findCustomerById(customerId) == null) {
            throw new CustomerNotFoundException(
                    "Customer not found with ID: " + customerId);
        }

        Collection<Order> orders =
                orderRepository.findOrdersByCustomerId(customerId);

        if (orders.isEmpty()) {
            System.out.println("No orders found for this customer.");
            return;
        }

        for (Order order : orders) {
            System.out.println(order);
        }
    }

    // 5. Update Order Status
    public void updateOrderStatus(int orderId, String newStatus) {

        if (newStatus == null) {
            throw new InvalidInputException("Order status cannot be null");
        }

        String status = newStatus.trim().toUpperCase();

        if (!status.equals("PLACED") &&
            !status.equals("CONFIRMED") &&
            !status.equals("SHIPPED") &&
            !status.equals("DELIVERED") &&
            !status.equals("CANCELLED")) {

            throw new InvalidInputException("Invalid order status");
        }

        if (status.equals("CANCELLED")) {
            cancelOrder(orderId);
            return;
        }

        Order order = searchOrderById(orderId);

        if (order.getOrderStatus().equals("CANCELLED")) {
            throw new InvalidInputException(
                    "Cancelled order cannot be updated");
        }

        orderRepository.updateOrderStatus(orderId, status);
    }

    // 6. Cancel Order
    public void cancelOrder(int orderId) {

        Order order = searchOrderById(orderId);

        if (!order.getOrderStatus().equals("PLACED") &&
            !order.getOrderStatus().equals("CONFIRMED")) {

            throw new InvalidInputException(
                    "This order cannot be cancelled");
        }

        // Restore stock
        for (CartItem item : order.getCartItems()) {

            Product product =
                    productRepository.findProductById(item.getProductId());

            if (product != null) {
                product.setQuantity(
                        product.getQuantity() + item.getQuantity());
            }
        }

        orderRepository.updateOrderStatus(orderId, "CANCELLED");

        System.out.println("Order cancelled successfully!");
    }
}
