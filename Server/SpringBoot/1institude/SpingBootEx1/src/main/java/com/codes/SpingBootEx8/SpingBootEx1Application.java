package com.codes.SpingBootEx8;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.codes.SpingBootEx8.entity.Student;

@SpringBootApplication
public class SpingBootEx1Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context=SpringApplication.run(SpingBootEx1Application.class, args);
		
		
		 Student std=context.getBean(Student.class);
		 
		 System.out.println(std);
		
		System.out.println("hi..................");
	}

}
