package com.cooder.Ex5Annotations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Scope("prototype")
@Component("std")
public class Student {
	
	@Value("101")
	private int sid;
	@Value("ravi")
	private String name;
	@Value("26")
	private int age;
//	@Value("pedana")
	
	@Autowired
	private Address loc; // has-a
	public Student() {
		super();
		
		System.out.println("no parameter ");
	}
	public Student(int sid, String name, int age, Address loc) {
		super();
		this.sid = sid;
		this.name = name;
		this.age = age;
		this.loc = loc;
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
	public Address getLoc() {
		return loc;
	}
	public void setLoc(Address loc) {
		this.loc = loc;
	}
	@Override
	public String toString() {
		return "Student [sid=" + sid + ", name=" + name + ", age=" + age + ", loc=" + loc + "]";
	}
	
	
	
	

}
