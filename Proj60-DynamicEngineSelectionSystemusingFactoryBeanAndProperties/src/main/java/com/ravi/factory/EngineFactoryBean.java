package com.ravi.factory;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.ravi.sbeans.DieselEngine;
import com.ravi.sbeans.ElectricEngine;
import com.ravi.sbeans.IEngine;
import com.ravi.sbeans.PetrolEngine;
@Component("engineFactoryBean")
public class EngineFactoryBean implements FactoryBean<IEngine>{

	@Value("${engine.type}")
	private String type;
	
	@Override
	public IEngine getObject() throws Exception {
		//System.out.println("EngineFactoryBean.getObject()");
		switch(type) {
		case "petrol":
			return new PetrolEngine();
			
		case "diesel":
			return new DieselEngine();
			
		case "electric":
			return new ElectricEngine();
			
		default :
			throw new IllegalArgumentException("Invalid engine type:");
		}
	}

	@Override
	public @Nullable Class<?> getObjectType() {
		//System.out.println("EngineFactoryBean.getObjectType()");
		return IEngine.class;
		
	}
	
	@Override
	public boolean isSingleton() {
		//System.out.println("EngineFactoryBean.isSingleton()");
		return true;
	}

}
