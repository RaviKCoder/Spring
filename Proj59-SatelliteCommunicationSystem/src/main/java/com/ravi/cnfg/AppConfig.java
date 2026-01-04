package com.ravi.cnfg;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.ImportResource;
import org.springframework.stereotype.Component;

@Component
@ComponentScan(basePackages = {"com.ravi.sbeans","com.ravi.commons"})
@ImportResource("com/ravi/xml/applicationContext.xml")
public class AppConfig {

}
