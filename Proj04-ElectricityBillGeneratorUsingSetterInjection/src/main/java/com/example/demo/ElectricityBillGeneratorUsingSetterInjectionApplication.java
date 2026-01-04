package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class ElectricityBillGeneratorUsingSetterInjectionApplication {

	public static void main(String[] args) {
		ApplicationContext ac=new ClassPathXmlApplicationContext("bean.xml");
		ElectricityBillGenerator electricitybillgenerator = ac.getBean(ElectricityBillGenerator.class);
		
		System.out.println("Total Electricity Bill: "+electricitybillgenerator.generateBill());
	}
}
