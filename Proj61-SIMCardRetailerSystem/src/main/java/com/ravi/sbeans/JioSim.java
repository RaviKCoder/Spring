package com.ravi.sbeans;

import org.springframework.stereotype.Component;

@Component("jioSim")
public class JioSim implements ISimCard{

	@Override
	public String getSimDetails() {
		
		return "Jio SIM: 5G Network + OTT Pack, ₹399/month";
	}

}
