package com.nit.sbean;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class ApplianceFactory {

	@Autowired
	Map<String, Applience> map;
	public Applience getApplience(String type)
	{
       return map.get(type);
	}
}
