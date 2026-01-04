package com.ravi.sbeans;

import org.springframework.stereotype.Component;

@Component("creditCardPayment")
public class CreditCardPayment implements IPayment{

	@Override
	public String pay(double amount) {
		
		return "Payment of "+amount+" made via Credit Card";
	}

}
