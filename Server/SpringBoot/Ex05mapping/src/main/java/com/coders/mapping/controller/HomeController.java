package com.coders.mapping.controller;

import org.springframework.web.bind.annotation.RestController;

import com.coders.mapping.model.Person;
import com.coders.mapping.service.ServiceClass;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class HomeController {
	
	@Autowired
	ServiceClass service;
	
	@PostMapping("/save")
	public String postMethodName(@RequestBody Person p) {
		
		
		service.insertPerson(p);
		return "data insereted";
	}
	

}
