package com.ravi.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ravi.cnfg.AppConfig;
import com.ravi.sbeans.RentalManager;

public class Main {

	public static void main(String[] args) {
		try(AnnotationConfigApplicationContext ac=new AnnotationConfigApplicationContext(AppConfig.class);){
			RentalManager rentalManager = ac.getBean(RentalManager.class);
			rentalManager.givenInRent("Rajesh kumar");
			
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}
