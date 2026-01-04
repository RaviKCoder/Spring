package com.ravi.service;

import org.springframework.stereotype.Component;

@Component("busService")
public class BusTransportService implements TransportService{

	@Override
	public void book(String source, String destination) {
		
		System.out.println("Booking Bus from <"+source+"> to <"+destination+">");
	}

}
