package com.ravi.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ravi.cnfg.AppConfig;
import com.ravi.sbeans.Car;

public class Main {

	public static void main(String[] args) {
		try(AnnotationConfigApplicationContext ac=new AnnotationConfigApplicationContext(AppConfig.class);){
			Car car = ac.getBean(Car.class);
			car.showCarDetails();
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

}
