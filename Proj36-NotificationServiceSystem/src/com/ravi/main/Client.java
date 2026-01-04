package com.ravi.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ravi.cnfg.AppConfig;
import com.ravi.sbeans.NotificationFactory;
import com.ravi.sbeans.Notifier;

public class Client {

	public static void main(String[] args) {
		try(AnnotationConfigApplicationContext ac=new AnnotationConfigApplicationContext(AppConfig.class);){
			NotificationFactory notificationFactory = ac.getBean(NotificationFactory.class);
			Notifier notifier = notificationFactory.getNotifier("emailNotifier");
			notifier.sendNotification("Sending Email Notification: Your order has been shipped!");
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
