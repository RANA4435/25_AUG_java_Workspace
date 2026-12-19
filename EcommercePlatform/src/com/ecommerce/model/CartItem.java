
package com.ecommerce.model;

public class CartItem {

	// Private data members
	private int productId;
	private String productName;
	private double price;
	private int quantity;
	private double totalPrice;

	// Parameterized constructor
	public CartItem(int productId, String productName, double price, int quantity) {

		this.productId = productId;
		this.productName = productName;
		this.price = price;
		this.quantity = quantity;

		// Automatically calculate total price
		this.totalPrice = price * quantity;
	}

	// Getter and Setter for productId
	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	// Getter and Setter for productName
	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	// Getter and Setter for price
	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
		this.totalPrice = price * quantity;
	}

	// Getter and Setter for quantity
	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
		this.totalPrice = price * quantity;
	}

	// Getter and Setter for totalPrice
	public double getTotalPrice() {
		return totalPrice;
	}

	public void setTotalPrice(double totalPrice) {
		this.totalPrice = totalPrice;
	}

	// Method to calculate total price
	public double calculateTotalPrice() {
		return price * quantity;
	}
}
