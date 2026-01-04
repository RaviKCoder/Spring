package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class PaymentProcessor {
	@Autowired
	@Qualifier("googlePayService")
	PaymentService paymentService;

	public void processPayment(double amount) {
		paymentService.pay(amount);
	}
}
