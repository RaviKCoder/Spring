package com.ravi.sbeans;

import org.springframework.stereotype.Component;

@Component("smsNotification")
public class SMSNotification implements NotificationStrategy{

	@Override
	public void send(String message) {
		System.out.println("Notification sent successfully via sms:");
		System.out.println(message);
	}
}
