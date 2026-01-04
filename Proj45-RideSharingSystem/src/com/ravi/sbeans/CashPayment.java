package com.ravi.sbeans;

import org.springframework.stereotype.Component;

@Component("cashPayment")
public class CashPayment implements PaymentMethod{

	@Override
	public String pay(double amount) {
		
		return "Paid <"+amount+"> in Cash";
	}

}
