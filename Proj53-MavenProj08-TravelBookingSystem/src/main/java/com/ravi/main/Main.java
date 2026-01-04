package com.ravi.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ravi.cnfg.AppConfig;
import com.ravi.sbeans.BookingManager;

public class Main {

	public static void main(String[] args) {
		try(AnnotationConfigApplicationContext ac=new AnnotationConfigApplicationContext(AppConfig.class);){
			BookingManager bookingManager = ac.getBean(BookingManager.class);
			bookingManager.bookTravel("Hyd", "Delhi");
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}
