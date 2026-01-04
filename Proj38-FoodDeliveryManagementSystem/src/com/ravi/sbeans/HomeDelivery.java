package com.ravi.sbeans;

public class HomeDelivery implements DeliveryMethod{

	@Override
	public void deliverFood(String restaurantName, String dishName) {
		System.out.println("Home delivery from ["+restaurantName+"]: Enjoying ["+dishName+"].");	
	}
}
