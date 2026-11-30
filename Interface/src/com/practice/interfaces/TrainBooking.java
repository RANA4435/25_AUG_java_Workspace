package com.practice.interfaces;

public class TrainBooking implements IBooking {

	@Override
	public void book() {
		System.out.println("Book the train tickect because its cheaper and convinient to travel");

	}

	
	public  void payment() {
		System.out.println("Payments is Successful");
	}

}
