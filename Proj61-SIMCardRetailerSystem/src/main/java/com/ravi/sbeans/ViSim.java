package com.ravi.sbeans;

import org.springframework.stereotype.Component;

@Component("viSim")
public class ViSim implements ISimCard{

	@Override
	public String getSimDetails() {
		
		return "Vi SIM: 4G Network, ₹249/month";
	}

}
