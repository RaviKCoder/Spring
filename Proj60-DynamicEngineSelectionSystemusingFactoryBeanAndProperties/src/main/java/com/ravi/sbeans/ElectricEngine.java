package com.ravi.sbeans;

import org.springframework.stereotype.Component;

@Component("electricEngine")
public class ElectricEngine implements IEngine{

	@Override
	public String start() {
		return "Starting Electric Engine — silent power!";
	}

}
