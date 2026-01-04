package com.ravi.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("storageManager")
@Scope("singleton")
public class StorageManager {

    private final DatabaseStorageService databaseStorageService;
	
	@Autowired
	@Qualifier("databaseStorageService")
	StorageService storageService;

    StorageManager(DatabaseStorageService databaseStorageService) {
        this.databaseStorageService = databaseStorageService;
    }

	public void  save(String file) {
		System.out.println("StorageManager hashCode: "+this.hashCode());
		System.out.println("DatabaseStorageService hashCode: "+storageService.hashCode());
		storageService.store(file);
		
		System.out.println("----------------------------------------------------------------");
	}
}
