package com.codes.SpingBootEx8.entity;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Address0 implements Address1 {
	
	@Value("ap")
	private String city;
	@Value("vijayawada")
	private String loc;
	public Address0(String city, String loc) {
		super();
		this.city = city;
		this.loc = loc;
	}
	public Address0() {
		super();
//		System.out.println("address0");
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getLoc() {
		return loc;
	}
	public void setLoc(String loc) {
		this.loc = loc;
	}
	@Override
	public String toString() {
		return "Address [city=" + city + ", loc=" + loc + "]";
	}
	

}
