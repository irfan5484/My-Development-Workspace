package com.coders.jwt.controller;

import org.springframework.web.bind.annotation.RestController;

import com.coders.jwt.dto.LoginRequest;
import com.coders.jwt.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
public class HomeController {

	@Autowired
	UserService service;
	
	@PostMapping("/signin")
	public String login(@RequestBody LoginRequest request) {
		//TODO: process POST request
		
		return service.login(request);
	}
	
	@GetMapping("/hai")
	public String getMethodName() {
		return "hai.................";
	}
	
	
	
	
}
