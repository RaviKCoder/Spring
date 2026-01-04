package com.ravi.cnfg;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ImportResource;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan(basePackages = "com.ravi.sbeans")
@ImportResource("classpath:com/ravi/xmlfile/applicationContext.xml")
@PropertySource("classpath:com/ravi/commons/student.properties")
public class AppConfig {

}
