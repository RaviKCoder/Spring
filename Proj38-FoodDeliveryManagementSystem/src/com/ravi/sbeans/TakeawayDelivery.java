package com.ravi.sbeans;

public class TakeawayDelivery implements DeliveryMethod{

	@Override
	public void deliverFood(String restaurantName, String dishName) {
		System.out.println("Takeaway from ["+restaurantName+"]: Enjoying ["+dishName+"].");	
	}
}




