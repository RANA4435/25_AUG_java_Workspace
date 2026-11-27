package com.interface13;

public class BusBooking implements IDiscount{

	@Override
	public void doApplyDiscount(int amount, int rate) {
		 rate=15;
		int discount = amount-(amount*rate/100);
		System.out.println("Print the discount="+discount);
		
	}

}
