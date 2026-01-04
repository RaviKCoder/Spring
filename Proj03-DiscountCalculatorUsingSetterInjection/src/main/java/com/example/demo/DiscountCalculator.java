package com.example.demo;

import java.time.LocalDate;

public class DiscountCalculator {
	LocalDate currentDate;
	double price;
	
	public void setCurrentDate(LocalDate currentDate) {
		this.currentDate = currentDate;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	
	public double calculateDiscount()
	{
		double discountedPrice;
		if(currentDate.getDayOfWeek().equals("Saturday") || currentDate.getDayOfWeek().equals("Sunday"))
		{
			System.out.println("Day of the Week is :"+currentDate.getDayOfWeek());
			System.out.println("Price is :"+price);
			
			discountedPrice=price-(price*0.2);
			return discountedPrice;
		}
		else
		{
			System.out.println("Day of the Week is :"+currentDate.getDayOfWeek());
			System.out.println("Price is :"+price);
			
			discountedPrice=price-(price*0.1);
			return discountedPrice;
		}
	}
}
