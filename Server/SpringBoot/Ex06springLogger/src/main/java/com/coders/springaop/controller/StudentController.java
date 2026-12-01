package com.coders.springaop.controller;

import org.springframework.web.bind.annotation.RestController;

import com.coders.springaop.model.Student;
import com.coders.springaop.service.StudenttService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

import org.hibernate.property.access.spi.GetterMethodImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
public class StudentController {
	
	@Autowired
	StudenttService service;
	@PostMapping("/save")
	public String postMethod(@RequestBody Student entity) {
		
		service.insertStudent(entity);
		
		return "student instereted.............";
	}
	
	@GetMapping("/show")
	public List<Student> getMethod() {
		return service.printAllStudents();
	}
	
	
	

}
