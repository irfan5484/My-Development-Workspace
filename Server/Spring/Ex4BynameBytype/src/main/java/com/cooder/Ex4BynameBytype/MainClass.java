package com.cooder.Ex4BynameBytype;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;



public class MainClass {
	public static void main(String[] args) {
		
		
		ApplicationContext context = new ClassPathXmlApplicationContext("com/cooder/Ex4BynameBytype/confiffiles/config.xml");
		
		System.out.println("xml uploaded");
		
		Student s= (Student) context.getBean("std");
		System.out.println(s);
		
		
		
	}
 
}
