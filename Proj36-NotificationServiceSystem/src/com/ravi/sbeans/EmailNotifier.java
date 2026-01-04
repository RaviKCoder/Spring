package com.ravi.sbeans;

import org.springframework.stereotype.Component;

@Component("emailNotifier")
public class EmailNotifier implements Notifier{

	@Override
	public void sendNotification(String message) {
		System.out.println(message);	
	}
}
