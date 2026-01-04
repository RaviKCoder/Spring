package com.ravi.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("satelliteControlCenter")
public class SatelliteControlCenter {
	
	@Autowired 
	@Qualifier("selectedSatellite")
	ISatellite iSatellite;
	
	public void activateSatellite(String location) {
		String transmitSignal = iSatellite.transmitSignal(location);
		System.out.println(transmitSignal);
	}	
}
