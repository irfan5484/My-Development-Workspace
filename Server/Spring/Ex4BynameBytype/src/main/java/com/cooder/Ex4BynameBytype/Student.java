package com.cooder.Ex4BynameBytype;

public class Student {
	private int sid;
	private String name;
	private int age;
	private Address loc;
	public Student() {
		super();
		System.out.println("No parameterized constered ");
	}
	public Student(int sid, String name, int age, Address loc) {
		super();
		this.sid = sid;
		this.name = name;
		this.age = age;
		this.loc = loc;
		System.out.println("parameterized constered ");
		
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


