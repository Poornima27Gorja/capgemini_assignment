package com.lpu.autoWiredAnnotation.personAdhar;

import org.springframework.stereotype.Component;

@Component
public class Apple implements Fruit{
	
	@Override
	public void eat() {
		System.out.println("Eat Apple");
	}
}