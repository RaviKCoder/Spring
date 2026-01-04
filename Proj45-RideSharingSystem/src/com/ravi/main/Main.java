package com.ravi.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ravi.cnfg.AppConfig;
import com.ravi.sbeans.RideController;

public class Main {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext ac=new AnnotationConfigApplicationContext(AppConfig.class);
		RideController rideController = ac.getBean(RideController.class);
		
		rideController.bookCar(300.0);
		rideController.bookBike(200.0);
		rideController.bookAuto(100.0);
	}
}
