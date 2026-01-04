package com.ravi.main;

import java.util.Scanner;

import com.ravi.sbeans.DineInDelivery;
import com.ravi.sbeans.FoodDelivery;
import com.ravi.sbeans.HomeDelivery;

public class Main {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		FoodDelivery foodDelivery=new FoodDelivery();
		
		System.out.print("Enter the delivery method: ");
		String deliveryMethod=sc.nextLine();
		
		System.out.print("Enter restaurant name: ");
		String restaurantName=sc.nextLine();
		
		System.out.print("Enter dishName: ");
		String dishName=sc.nextLine();
		
		if(deliveryMethod.equalsIgnoreCase("Dine-In")) {
			foodDelivery.setDeliveryMethod(new DineInDelivery());
		}
		else if(deliveryMethod.equalsIgnoreCase("Takeaway")) {
			foodDelivery.setDeliveryMethod(new HomeDelivery());
		}
		else if(deliveryMethod.equalsIgnoreCase("Home Delivery")) {
			foodDelivery.setDeliveryMethod(new HomeDelivery());
		}
		
		else {
			throw new IllegalArgumentException("Invalid argument");
		}
		
		foodDelivery.executeDelivery(restaurantName, dishName);	
	}
}



