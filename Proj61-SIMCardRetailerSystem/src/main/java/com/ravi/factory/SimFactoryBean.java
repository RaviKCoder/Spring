package com.ravi.factory;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.ravi.sbeans.AirtelSim;
import com.ravi.sbeans.ISimCard;
import com.ravi.sbeans.JioSim;
import com.ravi.sbeans.ViSim;

@Component("simFactoryBean")
public class SimFactoryBean implements FactoryBean<ISimCard>{

	@Value("${sim.type}")
	private String type;
	
	@Override
	public ISimCard getObject() throws Exception {
		
		switch(type) {
		
		case "jio":
			return new JioSim();
			
		case "airtel":
			return new AirtelSim();
			
		case "vi":
			return new ViSim();
			
		default:
			throw new IllegalArgumentException("Invalid sime type");
					
		}
	}

	@Override
	public @Nullable Class<?> getObjectType() {
		
		return ISimCard.class;
	}
	
	@Override
	public boolean isSingleton() {
		return true;
	}

}
