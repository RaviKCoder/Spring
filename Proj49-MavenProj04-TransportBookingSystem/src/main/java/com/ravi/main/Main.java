package com.ravi.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ravi.cnfg.AppConfig;
import com.ravi.service.BookingManager;
import com.ravi.service.FlightTransportService;
import com.ravi.service.TransportService;

public class Main {
	

	public static void main(String[] args) {
		try(AnnotationConfigApplicationContext ac=new AnnotationConfigApplicationContext(AppConfig.class);){
			BookingManager manager1 = ac.getBean(BookingManager.class);
			BookingManager manager2 = ac.getBean(BookingManager.class);
			
			manager1.bookTicket("Hyderabad", "Mumbai");
			manager2.bookTicket("Delhi", "Chennai");
			
			System.out.println("manager1 hashcode: "+manager1.hashCode());
			System.out.println("manager2 hashcode: "+manager2.hashCode());
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}
