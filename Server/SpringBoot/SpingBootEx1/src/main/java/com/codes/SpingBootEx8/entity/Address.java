package com.codes.SpingBootEx8.entity;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Address implements Address1 {
	
	@Value("tg")
	private String city;
	@Value("hyd")
	private String loc;
	public Address(String city, String loc) {
		super();
		
		this.city = city;
		this.loc = loc;
	}
	public Address() {
		super();
//		System.out.println("address");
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
