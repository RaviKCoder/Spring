package com.ravi.sbeans;

import org.springframework.stereotype.Component;

@Component("dieselEngine")
public class DieselEngine implements IEngine{

	@Override
	public String start() {
		return "Starting Diesel Engine — high torque mode!";
	}

}
