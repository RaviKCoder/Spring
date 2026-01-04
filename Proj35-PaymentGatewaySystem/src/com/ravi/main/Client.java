package com.ravi.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ravi.confg.AppConfig;
import com.ravi.sbeans.PaymentFactory;
import com.ravi.sbeans.PaymentProcessor;

public class Client {

	public static void main(String[] args) {
		try(AnnotationConfigApplicationContext ac=new AnnotationConfigApplicationContext(AppConfig.class);){
			PaymentFactory paymentFactory = ac.getBean(PaymentFactory.class);
			PaymentProcessor paymentProcessor = paymentFactory.getPaymentProcessor("creditCardProcessor");
			paymentProcessor.processPayment(5000.0);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
