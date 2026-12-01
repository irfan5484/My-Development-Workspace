package com.coders.EX10springoauth.controller;



import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;






@RestController
public class HomeController {
	
	@GetMapping("/hai")
	public String getMethodName() {
		return "hai";
	}
	
	@GetMapping("/hello")
	public String getMethodName1() {
		return "hello";
	}
	
	
	
	@GetMapping("/info")
	public Object getMethodName3(@AuthenticationPrincipal OAuth2User user) {
		return user.getAttributes();
	}
	
	
	
}
