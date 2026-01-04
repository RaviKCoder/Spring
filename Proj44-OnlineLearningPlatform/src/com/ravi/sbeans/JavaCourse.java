package com.ravi.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("javaCourse")
public class JavaCourse implements Course{

	@Autowired
	@Qualifier("onlineDelivery")
	DeliveryMode deliveryMode;
	
	@Override
	public String getCourseName() {
		return "Java Programming"+" uses "+deliveryMode.deliver("Online Delivery");
	}
}
