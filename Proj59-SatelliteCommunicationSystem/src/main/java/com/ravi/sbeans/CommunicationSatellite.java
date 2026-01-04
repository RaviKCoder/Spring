package com.ravi.sbeans;

import org.springframework.stereotype.Component;

@Component("communicationSatellite")
public class CommunicationSatellite implements ISatellite{

	@Override
	public String transmitSignal(String location) {
		
		return "Transmitting communication signals to "+location;
	}

}
