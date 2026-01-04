package com.ravi.sbeans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("application")
public class Application {

	@Value("${app.name}")
	private String name;
	
	@Value("${app.version}")
	private String version;
	
	@Value("${app.description}")
	private String description;
	
	@Value("${app.author}")
	private String author;
	
	@Value("${app.contactEmail}")
	private String contactEmail;
	
	@Value("${app.maxUsers}")
	private int maxUsers;

	@Override
	public String toString() {
		return "Application [name=" + name + ", version=" + version + ", description=" + description + ", author="
				+ author + ", contactEmail=" + contactEmail + ", maxUsers=" + maxUsers + "]";
	}
	
	
}
