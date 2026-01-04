package com.ravi.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("storageManager")
public class StorageManager {

	@Autowired
	@Qualifier("fileSystemStorageService")
	StorageService storageService;
	
	public void giveStorage(String fileName) {
		storageService.store(fileName);
	}
}
