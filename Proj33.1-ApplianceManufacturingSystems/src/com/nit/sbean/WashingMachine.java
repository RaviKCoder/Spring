package com.nit.sbean;

import org.springframework.stereotype.Component;

@Component("wm")
public class WashingMachine implements Applience{

	@Override
	public void manufacture() {
	System.out.println("Manufacturing Washing Machine with smart sensors.\r\n"
				+ "");	
	}

}
