package com.ravi.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ravi.cnfg.AppConfig;
import com.ravi.sbeans.Vehicle;
import com.ravi.sbeans.VehicleFactory;

public class Client {
	public static void main(String[] args) {
		try(AnnotationConfigApplicationContext ac=new AnnotationConfigApplicationContext(AppConfig.class);){
		VehicleFactory vehicleFactory = ac.getBean(VehicleFactory.class);
			Vehicle vehicle = vehicleFactory.getVehicle("car");
			vehicle.assemble();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}
