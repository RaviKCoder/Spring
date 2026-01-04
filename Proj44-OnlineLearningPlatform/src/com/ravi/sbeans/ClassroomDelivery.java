package com.ravi.sbeans;

import org.springframework.stereotype.Component;

@Component("classroomDelivery")
public class ClassroomDelivery implements DeliveryMode {

	@Override
	public String deliver(String courseName) {
		
		return courseName;
	}

}
