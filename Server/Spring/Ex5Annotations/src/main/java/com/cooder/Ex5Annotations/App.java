package com.cooder.Ex5Annotations;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class App 
{
    public static void main( String[] args )
    {
    	
    	ApplicationContext context= new AnnotationConfigApplicationContext(ConfigurationClass.class);
    	System.out.println("ok..........");
    	
    	
    	Student s=(Student) context.getBean("std");
    	System.out.println(s);
    	
//    	String s=(String) context.getBean("getObject");
//    	System.out.println(s);
//    	
    }
}
