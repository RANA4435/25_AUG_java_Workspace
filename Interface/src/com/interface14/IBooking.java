package com.interface14;

public interface IBooking {
	public abstract void book();
	public abstract void cancelBooking();
	public abstract void  checkStatus();
	SearchResult search();
	
	
	public default void autoUpgrade() {
		
	}

}
