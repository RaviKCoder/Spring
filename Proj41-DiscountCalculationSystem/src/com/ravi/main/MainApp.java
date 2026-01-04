package com.ravi.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ravi.cnfg.AppConfig;
import com.ravi.sbeans.BillingService;

public class MainApp {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext ac=new AnnotationConfigApplicationContext(AppConfig.class);
		BillingService billingService = ac.getBean(BillingService.class);
		billingService.generateBill(1000.0);
	}
}
