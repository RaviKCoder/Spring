package com.ravi.service;

public class PriceCalculator {
	
	public double calculateFinalPrice(double basePrice, double taxPercentage){
		if(basePrice<=0 || taxPercentage<0) {
			throw new IllegalArgumentException("Invalid basePrice or taxpercentage");
		}
		
		return basePrice + (basePrice * taxPercentage / 100);	
	}
	
	public boolean isDiscountApplicable(double amount){
		
		return amount>=500;
		
		
	}

}
