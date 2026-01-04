package com.ravi.sbeans;

import org.springframework.stereotype.Component;

@Component("smsNotifier")
public class SmsNotifier implements Notifier{

	@Override
	public void sendNotification(String message) {
		System.out.println(message);	
	}
}
