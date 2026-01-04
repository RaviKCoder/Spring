package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class VehicleManufacturingAndServiceManagementSystemApplication {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext ac=new ClassPathXmlApplicationContext("SpringConfig.xml");
		ServiceCenter serviceCenter = ac.getBean(ServiceCenter.class);
		serviceCenter.performService();
	}
}
