package com.ravi.sbeans;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("bikeRentalService")
@Scope("prototype")
public class BikeRentalService implements VehicleService{

	@Override
	public void rent(String customer) {
		System.out.println("Renting Bike to <"+customer+">");
		
	
	}

}
