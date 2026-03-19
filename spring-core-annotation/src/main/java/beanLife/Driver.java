package beanLife;

//import org.springframework.context.ApplicationContext;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class Driver {
	public static void main(String args[]) {
	AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(BeanLifeCycle.class);
			BeanLifeCycle bean = context.getBean(BeanLifeCycle.class);
	bean.useBean();
	context.close();
	
}
}