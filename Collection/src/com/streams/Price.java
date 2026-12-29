package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

class Prices {
	int price;
	String productName;
	int quantity;

	public Prices(int price, String productName, int quantity) {
		super();
		this.price = price;
		this.productName = productName;
		this.quantity = quantity;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	@Override
	public String toString() {
		return "Price:" + price;
	}

}

public class Price {
	public static void main(String[] args) {
		Prices p = new Prices(100, "Salt", 2);
		Prices p1 = new Prices(200, "Jaggery", 3);
		Prices p2 = new Prices(130, "cereals", 4);
		Prices p3 = new Prices(140, "Seeds", 6);

		List<Prices> list = Arrays.asList(p, p1, p2, p3);

		List<Prices> result = list.stream().sorted((a, b) -> Integer.compare(b.getPrice(), a.getPrice())).limit(2)
				.skip(1).collect(Collectors.toList());
		System.out.println(result);

	}

}
