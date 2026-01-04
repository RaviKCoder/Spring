package com.ravi.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("pythonCourse")
public class PythonCourse implements Course {

	@Autowired
	@Qualifier("recordedDelivery")
	DeliveryMode deliveryMode;
	@Override
	public String getCourseName() {
		return "Python for Beginners"+" uses "+deliveryMode.deliver("recordedDelivery");
	}
}
