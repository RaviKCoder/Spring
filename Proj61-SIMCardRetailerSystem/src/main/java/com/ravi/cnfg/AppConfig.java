package com.ravi.cnfg;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan(basePackages = {"com.ravi.sbeans","com.ravi.factory"})
@PropertySource("com/ravi/commons/retailer.properties")
public class AppConfig {

}
