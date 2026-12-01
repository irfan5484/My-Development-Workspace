package com.coders.Ex2Starters.controller;

import org.springframework.web.bind.annotation.RestController;

import com.coders.Ex2Starters.entity.Student;
import com.coders.Ex2Starters.service.StudentService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
public class StudentController {
	
	@Autowired
	StudentService service;
	
	@GetMapping("/student")
	public List<Student> displayStudents() {
		return service.getAllStudents();
	}
	
	
	@PostMapping("/student")
	public Student insertStudent(@RequestBody Student s) {
		
		
		
		return service.addStudent(s) ;
	}
	
	
	
	@GetMapping("/student/{a}")
	public Student displayById (@PathVariable int a) {
		return service.getStudentById(a);
	}
	
	@GetMapping("/students")
	public Student display(@RequestParam("b") int a) {
		return service.getStudentById(a);
	
	}
	
	
	
	
}
