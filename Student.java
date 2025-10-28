package com.steyreaoType;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;

import org.springframework.stereotype.Component;

//@ComponentScan(basePackages = "com.steyreaoType")
@Component("stud")
public class Student {

	@Value("120")
	private int id;
	@Value("ADNAN")
	private String name;
	
	@Value("#{add}")
	private List<String> address;

	public List<String> getAddress() {
		return address;
	}

	public void setAddress(List<String> address) {
		this.address = address;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + "]";
	}
	
	
	
	
}
