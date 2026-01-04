package com.ravi.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("retailer")
public class Retailer {

 

	@Value("${retailer.name}")
	private String name;
	
	@Value("${retailer.location}")
	private String location;
	
	@Autowired
	@Qualifier("simFactoryBean")
	ISimCard iSimCard;

   
	public void showSimInfo() {
		System.out.println("Retailer: "+name);
		System.out.println("Location: "+location);
		String simDetails = iSimCard.getSimDetails();
		System.out.println(simDetails);
	}

	
	
}
