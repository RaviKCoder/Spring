package com.ravi.sbeans;

import org.springframework.stereotype.Component;

@Component("petrolEngine")
public class PetrolEngine implements IEngine{

	@Override
	public String start() {
		
		return "Starting Petrol Engine — smooth ignition!";
	}

}
