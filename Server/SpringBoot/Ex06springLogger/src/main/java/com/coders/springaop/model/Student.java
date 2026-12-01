package com.coders.springaop.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "student")
public class Student {


	@Id
	@GeneratedValue(strategy =GenerationType.IDENTITY )
	private Integer sid;
	private String name;
	private Integer marks;
	public Student() {
		super();
	}
	public Student(Integer sid, String name, Integer marks) {
		super();
		this.sid = sid;
		this.name = name;
		this.marks = marks;
	}
	public Integer getSid() {
		return sid;
	}
	public void setSid(Integer sid) {
		this.sid = sid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Integer getMarks() {
		return marks;
	}
	public void setMarks(Integer marks) {
		this.marks = marks;
	}
	@Override
	public String toString() {
		return "Student [sid=" + sid + ", name=" + name + ", marks=" + marks + "]";
	}
	
	
	
}
