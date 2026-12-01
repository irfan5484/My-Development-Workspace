package com.coders.springdatajpa.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coders.springdatajpa.model.Student;
import com.coders.springdatajpa.repository.StudentRepo;

@Service
public class StudentService {

	
	@Autowired
	StudentRepo repo;
	
	
	public List<Student> getAllStudent() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}


	public Student insertStudentDetails(Student std) {
		// TODO Auto-generated method stub
		return repo.save(std);
}


	public Student getStudentById(int a) {
		// TODO Auto-generated method stub
		return repo.findById(a).get();
	}


	public List<Student> printStudentsBasedOnAge(int a) {
	    return repo.findByAgeGreaterThan(a);
	}


}
