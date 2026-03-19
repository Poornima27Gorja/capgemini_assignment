package com.lpu.controller;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.lpu.config.Config;
import com.lpu.entity.Car;
import com.lpu.sevice.Service;

public class CarController {
	
	  public static void main(String args[]) {
		  
		    ApplicationContext context=new AnnotationConfigApplicationContext(Config.class);
		    
		    Service service=context.getBean("service",Service.class);
		    Car c=context.getBean("car",Car.class);
		   
		     service.insertCar(c);		    
		    
		    
		    
	  }
}
