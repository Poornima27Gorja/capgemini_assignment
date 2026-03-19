package com.lpu;

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class Initializers extends AbstractAnnotationConfigDispatcherServletInitializer{

	protected Class<?> [] getRootConfigClasses() {
		return null;
	}

	
	protected Class<?> [] getServletConfigClasses() {
		return new Class[] {MyConfig.class};
	}

	
	protected String[] getServletMappings() {
		return new String[] {"/"};
	}
	
}