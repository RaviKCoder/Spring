
package com.ravi.main;

import java.util.Scanner;

import com.ravi.sbeans.BusTransportation;
import com.ravi.sbeans.FlightTransportation;
import com.ravi.sbeans.TrainTransportation;
import com.ravi.sbeans.TravelBooking;

public class Main {
	
	public static void main(String[] args) throws IllegalAccessException {
		Scanner sc=new Scanner(System.in);
		TravelBooking travelBooking=new TravelBooking();
		System.out.print("Enter your transportation method: ");
		String choice=sc.nextLine();
		System.out.print("Enter your destination: ");
		String destination=sc.nextLine();
		System.out.print("Enter your price: ");
		double price=sc.nextDouble();
		if(choice.equalsIgnoreCase("Bus")){
			travelBooking.setTransportation(new BusTransportation());
		}
		else if(choice.equalsIgnoreCase("Train")) {
			travelBooking.setTransportation(new TrainTransportation());
		}
		else if(choice.equalsIgnoreCase("Flight")) {
			travelBooking.setTransportation(new FlightTransportation());
		}
		else {
			throw new IllegalAccessException("Invalid argument");
		}
		
		travelBooking.executeBooking(destination, price);	
	}
}