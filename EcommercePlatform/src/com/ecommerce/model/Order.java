
package com.ecommerce.model;

import java.time.LocalDateTime;
import java.util.List;

public class Order {

	// Private data members
	private int orderId;
	private int customerId;
	private List<CartItem> cartItems;
	private double totalAmount;
	private String orderStatus;
	private LocalDateTime orderDate;

	// Parameterized constructor
	public Order(int orderId, int customerId, List<CartItem> cartItems, String orderStatus, LocalDateTime orderDate) {

		this.orderId = orderId;
		this.customerId = customerId;
		this.cartItems = cartItems;
		this.orderStatus = orderStatus;
		this.orderDate = orderDate;

		// Automatically calculate total amount
		this.totalAmount = calculateTotalAmount();
	}

	// Getter and Setter for orderId
	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	// Getter and Setter for customerId
	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	// Getter and Setter for cartItems
	public List<CartItem> getCartItems() {
		return cartItems;
	}

	public void setCartItems(List<CartItem> cartItems) {
		this.cartItems = cartItems;
		this.totalAmount = calculateTotalAmount();
	}

	// Getter and Setter for totalAmount
	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	// Getter and Setter for orderStatus
	public String getOrderStatus() {
		return orderStatus;
	}

	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
	}

	// Getter and Setter for orderDate
	public LocalDateTime getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(LocalDateTime orderDate) {
		this.orderDate = orderDate;
	}

	// Method to calculate total amount
	public double calculateTotalAmount() {

		double total = 0;

		for (CartItem item : cartItems) {
			total += item.calculateTotalPrice();
		}

		return total;
	}
	@Override
	public String toString() {

	    return "Order {" +
	            "orderId=" + orderId +
	            ", customerId=" + customerId +
	            ", cartItems=" + cartItems +
	            ", totalAmount=" + totalAmount +
	            ", orderStatus='" + orderStatus + '\'' +
	            ", orderDate=" + orderDate +
	            '}';
	}
}
