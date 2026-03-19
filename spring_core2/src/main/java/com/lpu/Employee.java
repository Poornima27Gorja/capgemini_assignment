package com.lpu;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component(value = "myEmployee")
public class Employee {
	//@Value("20")
	private int id;
	
	//@Value("Poori")
	private String name;
	
	//@Value("Cse")
	private String dept;

//	public Employee() {
//
//	}

	public Employee(@Value("27")int id, @Value("Tom")String name, @Value("Game")String dept) {
		this.id = id;
		this.name = name;
		this.dept = dept;
	}

	public int getId() {
		return id;
	}

	//@Value("23")
	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	//@Value("Jerry")
	public void setName(String name) {
		this.name = name;
	}

	public String getDept() {
		return dept;
	}

	//@Value("Cartoon")
	public void setDept(String dept) {
		this.dept = dept;
	}
}