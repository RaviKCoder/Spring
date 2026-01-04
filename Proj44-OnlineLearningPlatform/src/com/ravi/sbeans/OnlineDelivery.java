package com.ravi.sbeans;

import org.springframework.stereotype.Component;

@Component("onlineDelivery")
public class OnlineDelivery implements DeliveryMode {

	@Override
	public String deliver(String courseName) {
		
		return courseName;
	}

}
