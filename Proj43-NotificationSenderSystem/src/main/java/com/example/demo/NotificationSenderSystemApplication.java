package com.example.demo;

import java.lang.annotation.Annotation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class NotificationSenderSystemApplication {

	public static void main(String[] args) {
		try(AnnotationConfigApplicationContext ac=new AnnotationConfigApplicationContext(AppConfig.class);){
			NotificationService notificationService = ac.getBean(NotificationService.class);
			notificationService.notifyUser("Meeting at 4 PM");
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
}
