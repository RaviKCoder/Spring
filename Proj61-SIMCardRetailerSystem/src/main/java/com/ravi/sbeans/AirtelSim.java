package com.ravi.sbeans;

import org.springframework.stereotype.Component;

@Component("airtelSim")
public class AirtelSim implements ISimCard{

	@Override
	public String getSimDetails() {
		return "Airtel SIM: 5G Network, ₹299/month";
	}

}
