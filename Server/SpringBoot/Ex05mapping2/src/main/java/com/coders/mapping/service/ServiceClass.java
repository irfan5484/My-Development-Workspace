package com.coders.mapping.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coders.mapping.model.Person;
import com.coders.mapping.repository.PersonRepo;

@Service
public class ServiceClass {

	
	@Autowired
	PersonRepo repo;
	
	public void insertPerson(Person p) {
		
		repo.save(p);
		 
		
	}

}
