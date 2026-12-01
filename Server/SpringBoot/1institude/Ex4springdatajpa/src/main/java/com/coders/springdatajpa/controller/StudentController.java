package com.coders.springdatajpa.controller;

import org.springframework.web.bind.annotation.RestController;

import com.coders.springdatajpa.model.Student;
import com.coders.springdatajpa.service.StudentService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;



@RestController
@RequestMapping("/student")
public class StudentController {
	
	@Autowired
	StudentService service;
	
	@GetMapping("/")
	public List <Student>displayAllStudents() {
		return service.getAllStudent();
	}
	
	
	@PostMapping("/")
	public Student postMethodName(@RequestBody  Student std) {
		//TODO: process POST request
		
		return service.insertStudentDetails(std);
	}
	
	
	@GetMapping("/{a}")
	public Student getStudentById(@PathVariable int a) {
		return service.getStudentById(a);
	}
	
	
	@GetMapping("/age")
	public List<Student> getStudentsBasedOnAge(@RequestParam int a) {
		return service.printStudentsBasedOnAge(a);
	}
	

}
