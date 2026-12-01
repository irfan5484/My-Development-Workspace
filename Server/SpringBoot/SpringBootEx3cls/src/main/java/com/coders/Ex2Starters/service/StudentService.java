package com.coders.Ex2Starters.service;



import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.coders.Ex2Starters.entity.Student;

@Service
public class StudentService {
	
	List<Student>list=new ArrayList<Student>(Arrays.asList(
			
			new Student(1,"arun", 23, 88),
			new Student(2,"banti", 24, 86),
			new Student(3,"chandu", 23, 79),
			new Student(4,"durga", 25, 92)
			));

	public List<Student> getAllStudents() {
		// TODO Auto-generated method stub
		return list;
	}

	public Student addStudent(Student s) {
		
		list.add(s);
		
		return s;
	}

	public Student getStudentById(int a) {
		
		
		Student s=null;
		for(Student student : list) {
			if (student.getId()==a) {
				s=student;
				break;
			}
		}
		return s;
	}
	
	
	
	
	
	
	
	
}











