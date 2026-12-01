package com.codes.SpingBootEx8.entity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {

//	@Value("1")
	private int sid;
	
//	@Value("irfan")
	private String name;
	
//	@Value("20")
	private int age;
	
//	@Value("19")
	private int marks;
	
	@Autowired
//	@Qualifier("address0")
	private Address1 add;

//	@Autowired
//	public Student(@Value("1") int sid, @Value("irfan")String name, @Value("20")int age, @Value("15")int marks) {
	
	public Student(int sid, String name, int age, int marks, Address1 add) {
	super();
	this.sid = sid;
	this.name = name;
	this.age = age;
	this.marks = marks;
	this.add = add;
} 
	public Student() {
		super();
	}
	
	
	
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}
	
	
	public Address1 getAdd() {
		return add;
	}
	public void setAdd(Address1 add) {
		this.add = add;
	}
	@Override
	public String toString() {
		return "Student [sid=" + sid + ", name=" + name + ", age=" + age + ", marks=" + marks + ", add=" + add + "]";
	}
	
	
}
