package com.ravi.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

import org.springframework.stereotype.Component;

@Component("rentalManager")
public class RentalManager {

	@Autowired
	@Qualifier("bikeRentalService")
	VehicleService vehicleService1;
	
	@Autowired
	@Qualifier("bikeRentalService")
	VehicleService vehicleService2;
	
	@Autowired
	@Qualifier("carRentalService")
	VehicleService vehicleService3;
	
	@Autowired
	@Qualifier("carRentalService")
	VehicleService vehicleService4;
	
	public void givenInRent(String customer) {
		vehicleService1.rent(customer);
		
		System.out.println("BikeRentalService (prototype) new instance? "+(vehicleService1.hashCode()==vehicleService2.hashCode()));
		System.out.println("CarRentalService (singleton) same instance? "+(vehicleService3.hashCode()==vehicleService4.hashCode()));
	}


}
