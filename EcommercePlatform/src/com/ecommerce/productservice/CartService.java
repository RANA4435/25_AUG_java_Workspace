
package com.ecommerce.productservice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.ecommerce.model.Product;
import com.ecommerce.model.CartItem;

import com.ecommerce.productrepository.ProductRepository;

import com.ecommerce.exception.ProductNotFoundException;
import com.ecommerce.exception.InsufficientStockException;
import com.ecommerce.exception.InvalidInputException;

public class CartService {

    // Repository object
    private ProductRepository productRepository;

    // Store separate cart for each customer
    private Map<Integer, List<CartItem>> carts = new HashMap<>();

    // Constructor injection
    public CartService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Add product to cart
    public void addToCart(int customerId, int productId, int quantity) {

        if (quantity <= 0) {
            throw new InvalidInputException(
                "Quantity must be greater than zero!"
            );
        }

        Product product =
                productRepository.findProductById(productId);

        if (product == null) {
            throw new ProductNotFoundException(
                "Product not found with ID: " + productId
            );
        }

        if (product.getQuantity() < quantity) {
            throw new InsufficientStockException(
                "Available stock: " + product.getQuantity()
            );
        }

        List<CartItem> cart = carts.get(customerId);

        if (cart == null) {
            cart = new ArrayList<>();
            carts.put(customerId, cart);
        }

        // Check whether product already exists in cart
        for (CartItem item : cart) {

            if (item.getProductId() == productId) {

                int updatedQuantity =
                        item.getQuantity() + quantity;

                if (updatedQuantity > product.getQuantity()) {
                    throw new InsufficientStockException(
                        "Requested quantity exceeds available stock!"
                    );
                }

                item.setQuantity(updatedQuantity);

                System.out.println("Cart quantity updated successfully!");
                return;
            }
        }

        // Add new product to cart
        CartItem cartItem = new CartItem(
            product.getProductId(),
            product.getProductName(),
            product.getPrice(),
            quantity
        );

        cart.add(cartItem);

        System.out.println("Product added to cart successfully!");
    }


    // Remove product from cart
    public void removeFromCart(int customerId, int productId) {

        List<CartItem> cart = carts.get(customerId);

        if (cart == null || cart.isEmpty()) {
            throw new InvalidInputException("Cart is empty!");
        }

        for (CartItem item : cart) {

            if (item.getProductId() == productId) {

                cart.remove(item);

                System.out.println("Product removed from cart!");
                return;
            }
        }

        throw new ProductNotFoundException(
            "Product not found in cart with ID: " + productId
        );
    }


    // Increase product quantity
    public void increaseQuantity(
            int customerId, int productId, int quantity) {

        if (quantity <= 0) {
            throw new InvalidInputException(
                "Quantity must be greater than zero!"
            );
        }

        List<CartItem> cart = carts.get(customerId);

        if (cart == null) {
            throw new InvalidInputException("Cart is empty!");
        }

        for (CartItem item : cart) {

            if (item.getProductId() == productId) {

                Product product =
                        productRepository.findProductById(productId);

                if (product == null) {
                    throw new ProductNotFoundException(
                        "Product not found with ID: " + productId
                    );
                }

                int updatedQuantity =
                        item.getQuantity() + quantity;

                if (updatedQuantity > product.getQuantity()) {
                    throw new InsufficientStockException(
                        "Insufficient stock available!"
                    );
                }

                item.setQuantity(updatedQuantity);

                System.out.println("Quantity increased successfully!");
                return;
            }
        }

        throw new ProductNotFoundException(
            "Product not found in cart!"
        );
    }


    // Decrease product quantity
    public void decreaseQuantity(
            int customerId, int productId, int quantity) {

        if (quantity <= 0) {
            throw new InvalidInputException(
                "Quantity must be greater than zero!"
            );
        }

        List<CartItem> cart = carts.get(customerId);

        if (cart == null) {
            throw new InvalidInputException("Cart is empty!");
        }

        for (CartItem item : cart) {

            if (item.getProductId() == productId) {

                int updatedQuantity =
                        item.getQuantity() - quantity;

                if (updatedQuantity <= 0) {
                    cart.remove(item);
                    System.out.println("Product removed from cart!");
                } else {
                    item.setQuantity(updatedQuantity);
                    System.out.println("Quantity decreased successfully!");
                }

                return;
            }
        }

        throw new ProductNotFoundException(
            "Product not found in cart!"
        );
    }


    // View cart
    public void viewCart(int customerId) {

        List<CartItem> cart = carts.get(customerId);

        if (cart == null || cart.isEmpty()) {
            System.out.println("Your cart is empty!");
            return;
        }

        System.out.println("----- Shopping Cart -----");

        for (CartItem item : cart) {
            System.out.println(item);
        }

        System.out.println("Total Amount: " + calculateCartTotal(customerId));
    }


    // Calculate cart total
    public double calculateCartTotal(int customerId) {

        List<CartItem> cart = carts.get(customerId);

        double total = 0;

        if (cart == null) {
            return total;
        }

        for (CartItem item : cart) {
            total += item.calculateTotalPrice();
        }

        return total;
    }


    // Get cart items for order placement
    public List<CartItem> getCartItems(int customerId) {

        List<CartItem> cart = carts.get(customerId);

        if (cart == null || cart.isEmpty()) {
            throw new InvalidInputException("Cart is empty!");
        }

        return new ArrayList<>(cart);
    }


    // Clear cart after successful order
    public void clearCart(int customerId) {

        List<CartItem> cart = carts.get(customerId);

        if (cart != null) {
            cart.clear();
            System.out.println("Cart cleared successfully!");
        }
    }
}
