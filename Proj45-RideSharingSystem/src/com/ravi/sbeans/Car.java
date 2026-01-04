package com.ravi.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("car")
public class Car implements Vehicle{

	@Autowired
	@Qualifier("cardPayment")
	PaymentMethod paymentMethod;
	
	
	@Override
	public String ride() {
		
		return "Car ride started";
	}

}
