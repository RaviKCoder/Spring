//WishMessageGenerator.java (target spring bean class)
package com.nt.sbeans;

import java.time.LocalTime;

public class WishMessageGenerator {
	
	  private  LocalTime time; //HAS-A property
	  
	  public WishMessageGenerator() {
		  System.out.println("WishMessageGenerator:: 0-param constructor");
	   }
	  
	  //setter method for setter Injection
	  public  void setTime(LocalTime time) {
		  System.out.println("WishMessageGenerator.setTime()");
		  this.time=time;
	  }
	  
	    // business method
	  public  String  showWishMessage(String user) {
		  System.out.println("WishMessageGenerator.showWishMessage()");
		  // get current hour of the day
		  int hour=time.getHour();
		  if(hour<12)
			  return "Good Morning::"+user;
		  else if(hour<16)
			  return "Good AfterNoon::"+user;
		  else if(hour<20)
			  return "Good Evening::"+user;
		  else
			  return "Good Night::"+user;
		  }
}
