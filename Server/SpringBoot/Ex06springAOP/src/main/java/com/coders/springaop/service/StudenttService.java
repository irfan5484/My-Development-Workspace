package com.coders.springaop.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coders.springaop.model.Student;
import com.coders.springaop.repository.StudentRepo;

@Service
public class StudenttService {

	@Autowired
	StudentRepo repo;
	public void insertStudent(Student entity) {
		// TODO Auto-generated method stub
		
//		System.out.println(23/0);
		repo.save(entity);
		
	}
	public List<Student> printAllStudents() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

}
