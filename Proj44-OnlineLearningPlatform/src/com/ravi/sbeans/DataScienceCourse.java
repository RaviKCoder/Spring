package com.ravi.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("dataScienceCourse")
public class DataScienceCourse implements Course {

	@Autowired
	@Qualifier("classroomDelivery")
	DeliveryMode deliveryMode;
	
	@Override
	public String getCourseName() {
		
		return "Data Science with ML"+" uses "+deliveryMode.deliver("classroomDelivery");
	}
}
