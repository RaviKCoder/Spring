//DependencyInjectionTest.java
package com.nt.main;

import java.util.Arrays;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.nt.sbeans.WishMessageGenerator;

public class DependencyInjectionTest {

	public static void main(String[] args) {
		
		 //create IOC container of type ApplicationContext
		   try(FileSystemXmlApplicationContext  ctx=
				                new  FileSystemXmlApplicationContext("src/com/nt/cfgs/applicationContext.xml")){
		   //get target  Spring bean class object  ref
		/*   Object obj=ctx.getBean("wmg");
		   //type casting
		   WishMessageGenerator  generator=(WishMessageGenerator)obj;
		   //invoke the b.method
		   String  msg=generator.showWishMessage("raja");
		   System.out.println(msg);  */
		   }//try
		   catch(Exception e) {
			   e.printStackTrace();
		   }
	}

}
