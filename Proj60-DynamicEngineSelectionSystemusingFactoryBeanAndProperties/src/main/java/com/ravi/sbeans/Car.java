package com.ravi.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("car")
public class Car {
	
	@Value("${car.name}")
	String name;
	
	@Value("${car.price}")
	double price;
	
	

	@Autowired
	@Qualifier("engineFactoryBean")
	IEngine iEngine;
	
	
	public void showCarDetails() {
		System.out.println("Car name: "+name);
		System.out.println("Car price: "+price);
		String start = iEngine.start();
		System.out.println(start);
	}
}
