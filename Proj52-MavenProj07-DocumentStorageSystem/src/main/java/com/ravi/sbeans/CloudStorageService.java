package com.ravi.sbeans;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("CloudStorageService")
@Scope("prototype")
public class CloudStorageService implements StorageService{

	@Override
	public void store(String fileName) {
		System.out.println("Storing <"+fileName+"> in Cloud Storage");
		
	}

}
