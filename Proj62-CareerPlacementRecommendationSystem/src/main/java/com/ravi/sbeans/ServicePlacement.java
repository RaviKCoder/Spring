package com.ravi.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class ServicePlacement {
	
	@Autowired
	@Qualifier("pStrategy")
	PlacementStrategy placementStrategy;
	
	public void detrails(Student st) {
		System.out.println(placementStrategy.recommendPlacement(st));
	}

}
