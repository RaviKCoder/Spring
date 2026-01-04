package com.ravi.sbeans;

import org.springframework.stereotype.Component;

@Component("weatherSatellite")
public class WeatherSatellite implements ISatellite{

	@Override
	public String transmitSignal(String location) {
		
		return "Transmitting weather data to "+location;
	}
}
