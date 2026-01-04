package com.ravi.sbeans;

import org.springframework.stereotype.Component;

@Component("navigationSatellite")
public class NavigationSatellite implements ISatellite{

	@Override
	public String transmitSignal(String location) {
	
		return "Transmitting GPS data to "+location;
	}

}
