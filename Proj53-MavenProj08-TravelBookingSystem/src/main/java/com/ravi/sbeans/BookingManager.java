package com.ravi.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

import org.springframework.stereotype.Component;

@Component("BookingManager")
public class BookingManager {
	
	@Autowired
	@Qualifier("TrainTransportService")
	TransportService transportService1;
	
	@Autowired
	@Qualifier("TrainTransportService")
	TransportService transportService2;
	
	public void bookTravel(String source,String destination) {
		transportService1.book(source, destination);
		
		System.out.println("TrainTransport (prototype) new instance? "+(transportService1.hashCode()==transportService2.hashCode()));
	}
}
