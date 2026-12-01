package com.coders.mapping.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="person")
public class Person {
	
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="pid")
	private Integer id;
	private String name;
	private Integer age;
//	@OneToOne(cascade = CascadeType.ALL)
	
	@OneToMany(cascade = CascadeType.ALL)
	@JoinColumn
	private List<Sim> sim;
	
	
//	private Adhar adhar;
//	public Person(Integer id, String name, Integer age, Adhar adhar) {
//		super();
//		this.id = id;
//		this.name = name;
//		this.age = age;
//		this.adhar = adhar;
//	}
	
	public Person() {
		super();
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Integer getAge() {
		return age;
	}
	public void setAge(Integer age) {
		this.age = age;
	}
	public Person(Integer id, String name, Integer age, List<Sim> sim) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.sim = sim;
	}
	public List<Sim> getSim() {
		return sim;
	}
	public void setSim(List<Sim> sim) {
		this.sim = sim;
	}
	@Override
	public String toString() {
		return "Person [id=" + id + ", name=" + name + ", age=" + age + ", sim=" + sim + "]";
	}
	
//	public Adhar getAdhar() {
//		return adhar;
//	}
//	public void setAdhar(Adhar adhar) {
//		this.adhar = adhar;
//	}
//	
//	@Override
//	public String toString() {
//		return "Person [id=" + id + ", name=" + name + ", age=" + age + ", adhar=" + adhar + "]";
//	}
//	
	
	
	
	
	
	

	

}
