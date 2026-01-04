package com.ravi.sbeans;

import org.springframework.stereotype.Component;

@Component("uPIPayment")
public class UPIPayment implements IPayment{

	@Override
	public String pay(double amount) {
		
		return "Payment of "+amount+" made via UPI Payment";
	}

}
