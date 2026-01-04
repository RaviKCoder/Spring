package com.ravi.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("paymentProcessor")
public class PaymentProcessor {
	
	@Autowired
	@Qualifier("selectedPayment")
	IPayment iPayment;
	
	public void processPayment(String customer, double amount) {
		System.out.print(customer+" ");
		String pay = iPayment.pay(amount);
		System.out.println(pay);
	}
}
