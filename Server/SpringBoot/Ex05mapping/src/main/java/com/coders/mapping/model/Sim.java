package com.coders.mapping.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Sim {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String provider;
	private Integer phno;
	public Sim(Integer id, String provider, Integer phno) {
		super();
		this.id = id;
		this.provider = provider;
		this.phno = phno;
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
	@Override
	public String toString() {
		return "Sim [id=" + id + ", provider=" + provider + ", phno=" + phno + "]";
	}
	
	

}
