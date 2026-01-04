package com.ravi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("bookingManager")
@Scope("singleton")
public class BookingManager {

	
	@Autowired
	@Qualifier("flightService")
	TransportService transportService;

	

	public void bookTicket(String src, String dest) {
		
		System.out.println("BookingManager HashCode: "+this.hashCode());
		System.out.println("TransportService HashCode: "+transportService.hashCode());
		transportService.book(src, dest);
		System.out.println("-----------------------------------------------------------");
	}

}
