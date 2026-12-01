package com.coders.EX10fe_be.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api")
//@CrossOrigin(origins ="http://localhost:5173/")
public class HomeController {
	
	@GetMapping("/message")
//	@CrossOrigin(origins ="http://localhost:5173/")
	public String getMethodName() {
		return "welcome to 606369_fe_be_poject";
	}
	
}
