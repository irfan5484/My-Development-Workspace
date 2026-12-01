package com.coders.Security.controller;

import org.springframework.web.bind.annotation.RestController;

import com.sun.net.httpserver.Request;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;





@RestController
public class HomeController {
	
	
	@GetMapping("/csrftoken")
	public CsrfToken gettingCsrf(HttpServletRequest request) {
		return (CsrfToken) request.getAttribute("_csrf");
	}
	
	

	@GetMapping("/abc")
	public String getMethodName1() {
		return "welcome to see abc method ";
	}
	
	@GetMapping("/xyz")
	public String getMethodName2() {
		return "welcome to see xyz method ";
	}
	
	@GetMapping("/view")
	public String getMethodName(HttpServletRequest request) {
		return "welcome to spring security project..............." +request.getSession().getId();
	}
	
	@PostMapping("/save")
	public String postMethodName() {
		//TODO: process POST request
		
		return "data inserted...................";
	}
	
	
}
