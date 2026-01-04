package com.example.demo;

public class PaymentService {
int paymentId;
OrderService orderService;

public void setPaymentId(int paymentId) {
	this.paymentId = paymentId;
}
public void setOrderService(OrderService orderService) {
	this.orderService = orderService;
}

public void processPayment() {
	System.out.println("Payment processed successfully");
}
}
