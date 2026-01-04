package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class VehicleEngineSelectionSystemApplication {

	public static void main(String[] args) {
		try(AnnotationConfigApplicationContext ac=new AnnotationConfigApplicationContext(AppConfig.class);){
			Vehicle vehicle = ac.getBean(Vehicle.class);
			vehicle.startVehicle();
		}catch (Exception e) {
			e.printStackTrace();
		}
		
	}

}
