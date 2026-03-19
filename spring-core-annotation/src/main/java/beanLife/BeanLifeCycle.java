package beanLife;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;


@Component
public class BeanLifeCycle {
	
	public BeanLifeCycle() {
		System.out.println("instantiation of Bean");
	}
	
	@PostConstruct  //executes after di
	public void initial() {
		System.out.println("initialization");
	}
	
	public void useBean() {
		System.out.println("Bean is in use");
	}
	
	@PreDestroy // before bean destruction
	public void destroy() {
		System.out.println("destry");
	}

}
