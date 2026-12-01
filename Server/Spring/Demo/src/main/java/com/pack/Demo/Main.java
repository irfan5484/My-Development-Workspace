package com.pack.Demo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	
	public static void main(String[] args) {
		ApplicationContext context =new ClassPathXmlApplicationContext("com/confi/config.xml");
		System.out.println(context);
		System.out.println("loaded..........");
	}

}
