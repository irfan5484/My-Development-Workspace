package com.cooder.Ex5Annotations;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages="com.cooder.Ex5Annotations")

public class ConfigurationClass {
	
//	
//	@Bean
//	public String getObject() {
//		String s = new String("hi");
//		return s;
//	}
//	
//	@Bean("std")
//	public Student getStudent() {
//		Student s= new Student();
//		return s;
//	}
//	
//	

}
