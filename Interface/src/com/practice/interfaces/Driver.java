package com.practice.interfaces;

public interface Driver {
	public static void main(String[] args) {
		
		IBooking.bookDone();
		
		IBooking book = new FlightBooking();
		book.book();
		
		System.out.println("first execution is succesful");
		
		IBooking.bookDone();
		
		IBooking book1= new TrainBooking();
		book1.book();
		book1.payment();

	}

}
