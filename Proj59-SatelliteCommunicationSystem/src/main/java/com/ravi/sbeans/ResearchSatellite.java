package com.ravi.sbeans;

import org.springframework.stereotype.Component;

@Component("researchSatellite")
public class ResearchSatellite implements ISatellite{

	@Override
	public String transmitSignal(String location) {
		return "Transmitting space research data to "+location;
	}

}
