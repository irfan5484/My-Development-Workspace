package com.coders.Ex2Starters.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

//@Controller
@RestController
public class HomeController {
	
	@Value("${app.name}")
	private String aa;
	
	@GetMapping("/hai")
	public String hai() {
		return aa;
	}
	
////	@RequestMapping("/welcome")
//	@GetMapping("/welcome")
////	@ResponseBody
//	public String greed() {
//		System.out.println("Welcome............");
//		return "welcome........";
//		
//	}
//		
////		@RequestMapping("/bye")
//	    @PostMapping("/bye")
////		@ResponseBody
//		public String greed1() {
//			System.out.println("bye............");
//			return "bye........";
//			
//		}
//		
}	
