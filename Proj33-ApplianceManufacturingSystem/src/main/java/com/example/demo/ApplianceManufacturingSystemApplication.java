package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class ApplianceManufacturingSystemApplication {

	public static void main(String[] args) {
		try(AnnotationConfigApplicationContext ac=new AnnotationConfigApplicationContext(AppConfig.class);){
			ApplianceFactory applianceFactory = ac.getBean(ApplianceFactory.class);
			Appliance appliance = applianceFactory.getAppliance("refrigerator");
			appliance.manufacture();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}
