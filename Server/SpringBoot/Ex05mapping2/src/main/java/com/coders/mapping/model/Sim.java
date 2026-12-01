package com.coders.mapping.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Sim {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String provider;
	private Integer phno;
	
//	@ManyToOne
//	private Person person;


	public Sim(Integer id, String provider, Integer phno) {
		super();
		this.id = id;
		this.provider = provider;
		this.phno = phno;
//		this.person = person;
	}
	public Sim() {
		super();
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getProvider() {
		return provider;
	}
	public void setProvider(String provider) {
		this.provider = provider;
	}
	public Integer getPhno() {
		return phno;
	}
	public void setPhno(Integer phno) {
		this.phno = phno;
	}
	
	
//	public Person getPerson() {
//		return person;
//	}
//	public void setPerson(Person person) {
//		this.person = person;
//	}
	
//	@Override
//	public String toString() {
//		return "Sim [id=" + id + ", provider=" + provider + ", phno=" + phno + "]";
//	}
//	
//	

}
