package com.interface13;

public class FlightBooking implements IDiscount{

	@Override
	public void doApplyDiscount(int amount, int rate) {
		int discount=amount-(amount*rate/100);
		System.out.println("print the discount="+discount); 
		
	}
    
     
}
