package com.ravi.sbeans;

import java.util.Map;

import org.springframework.stereotype.Component;

@Component("ShippingService")
public class ShippingService {

	Map<String, ShippingStrategy> map;

	public ShippingService(Map<String, ShippingStrategy> map) {
		super();
		this.map = map;
	}
	
	public double getShippingCost(String type, double weight) {
		
		System.out.print(type+" cost :");
		ShippingStrategy shippingStrategy = map.get(type);
		return shippingStrategy.calculateCost(weight);
	}
}
