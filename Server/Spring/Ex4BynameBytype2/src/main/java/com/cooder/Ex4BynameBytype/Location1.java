package com.cooder.Ex4BynameBytype;

public class Location1 implements Address {
	
	private String city;
	private int pincode;
	public Location1(String city, int pincode) {
		super();
		this.city = city;
		this.pincode = pincode;
	}
	public Location1() {
		super();
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public int getPincode() {
		return pincode;
	}
	public void setPincode(int pincode) {
		this.pincode = pincode;
	}
	@Override
	public String toString() {
		return "Address [city=" + city + ", pincode=" + pincode + "]";
	}
	
	
}