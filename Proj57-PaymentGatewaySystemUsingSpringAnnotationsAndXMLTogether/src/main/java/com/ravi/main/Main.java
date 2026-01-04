package com.ravi.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ravi.cnfg.AppConfig;
import com.ravi.sbeans.PaymentProcessor;

public class Main {

	public static void main(String[] args) {
		try(AnnotationConfigApplicationContext ac=new AnnotationConfigApplicationContext(AppConfig.class);){
			PaymentProcessor paymentProcessor = ac.getBean(PaymentProcessor.class);
			paymentProcessor.processPayment("Ravi", 5000.0);
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}
