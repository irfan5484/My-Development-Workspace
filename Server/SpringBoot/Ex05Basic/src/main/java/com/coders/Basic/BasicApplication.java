package com.coders.Basic;


import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.coders.Basic.entity.Student;

@SpringBootApplication
public class BasicApplication implements CommandLineRunner{

	public static void main(String[] args) {
		ApplicationContext context= SpringApplication.run(BasicApplication.class, args);
		
		
		System.out.println("app is starte -----");
		
//		Student s =context.getBean(Student.class);
//		System.out.println(s);
		
		
	}

	@Override
	public void run(String... args) throws Exception {
		
		System.out.print(" commandlinear is running.........");
		
	}

}
