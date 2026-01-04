package com.ravi.sbeans;

import org.springframework.stereotype.Component;

@Component("pushNotifier")
public class PushNotifier implements Notifier{

	@Override
	public void sendNotification(String message) {
		System.out.println(message);	
	}
}
