package com.interface13;

public class Driver {

    public static void main(String[] args) {

        IDiscount dis = new FlightBooking();

        dis.doApplyDiscount(1000, 10);

        dis = new BusBooking();

        dis.doApplyDiscount(1000, 20);
    }
}