package com.practice.interfaces;

public interface IBooking {
	public abstract void book();
	
	
	public default void payment() {
		paymentDone();
		System.out.println("Payment is successful");
	}
	
	public static void bookDone() {
		
		System.out.println("Booking started ");
		
	}
	private  void paymentDone() {
		System.out.println("Payments is done ");
	}

}
