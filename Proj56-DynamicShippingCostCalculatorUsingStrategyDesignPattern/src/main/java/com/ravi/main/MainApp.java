package com.ravi.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ravi.cnfg.AppConfig;
import com.ravi.sbeans.ShippingService;

public class MainApp {

	public static void main(String[] args) {
		try(AnnotationConfigApplicationContext ac=new AnnotationConfigApplicationContext(AppConfig.class);){
			ShippingService shippingService = ac.getBean(ShippingService.class);
			double shippingCost = shippingService.getShippingCost("airShipping", 5.0);
			System.out.println(shippingCost);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}
