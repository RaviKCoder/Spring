package com.ravi.sbeans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan(basePackages = "com.ravi")
@PropertySource("com/ravi/commons/info.properties")
public class AppConfig {
	
	@Value("${placement.type}")
	public String type;//it
	
	
	@Bean(name="pStrategy")
	public PlacementStrategy placementStrategy() {
		if(type.equalsIgnoreCase("it")) {
			return new ITPlacementStrategy();
		}
		else if(type.equalsIgnoreCase("core"))
		{
			return new CorePlacementStrategy();
		}
		else if(type.equalsIgnoreCase("mgmt")){
			return new ManagementPlacementStrategy();
		}
		else {
			throw new IllegalArgumentException("Invalid type.");
		}
	}

}
