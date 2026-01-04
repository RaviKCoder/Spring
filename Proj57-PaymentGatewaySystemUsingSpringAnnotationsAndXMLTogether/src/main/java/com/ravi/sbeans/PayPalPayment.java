package com.ravi.sbeans;

import org.springframework.stereotype.Component;

@Component("payPalPayment")
public class PayPalPayment implements IPayment{

	@Override
	public String pay(double amount) {
		
		return "Payment of "+amount+" made via PayPal Payment";
	}

}
