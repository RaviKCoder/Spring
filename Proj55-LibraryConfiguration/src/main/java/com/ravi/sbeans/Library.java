package com.ravi.sbeans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("library")
public class Library {

	@Value("${library.name}")
	private String name;
	
	@Value("${library.location}")
	private String location;
	
	@Value("${library.maxBooks}")
	private int maxBooks;
	
	@Value("${library.openingHours}")
	private String openingHours;
	
	@Value("${library.closedOn}")
	private String closedOn;
	
	
	@Value("${library.contactEmail}")
	private String contactEmail;

	
	
	public void displayLibraryInfo() {
		System.out.println("Library Name: "+name);
		System.out.println("Location: "+location);
		System.out.println("Max Books: "+maxBooks);
		System.out.println("Opening Hours: "+openingHours);
		System.out.println("Closed On: "+closedOn);
		System.out.println("Contact Email: "+contactEmail);
	}

//	@Override
//	public String toString() {
//		return "Library [name=" + name + ", location=" + location + ", maxBooks=" + maxBooks + ", openingHours="
//				+ openingHours + ", closedOn=" + closedOn + ", contactEmail=" + contactEmail + "]";
//	}
	
	
}
