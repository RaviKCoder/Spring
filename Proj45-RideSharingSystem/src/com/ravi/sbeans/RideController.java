package com.ravi.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;


@Component("rideController")
public class RideController {
	@Autowired
	@Qualifier("car")
	Vehicle vehicle1;
	
	@Autowired
	@Qualifier("cardPayment")
	PaymentMethod paymentMethod1;
	
	@Autowired
	@Qualifier("bike")
	Vehicle vehicle2;
	
	@Autowired
	@Qualifier("walletPayment")
	PaymentMethod paymentMethod2;
	
	@Autowired
	@Qualifier("auto")
	Vehicle vehicle3;
	
	@Autowired
	@Qualifier("cashPayment")
	PaymentMethod paymentMethod3;
	
	
	
	
	public void bookCar(double amount) {
		System.out.println(vehicle1.ride()+" "+paymentMethod1.pay(amount));
	}

	public void bookBike(double amount) {
		System.out.println(vehicle2.ride()+" "+paymentMethod2.pay(amount));
	}
	
	public void bookAuto(double amount) {
		System.out.println(vehicle3.ride()+" "+paymentMethod3.pay(amount));
	}


}
