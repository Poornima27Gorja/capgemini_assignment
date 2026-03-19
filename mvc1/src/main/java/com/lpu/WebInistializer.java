package com.lpu;

//import org.jspecify.annotations.Nullable;

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;


public class WebInistializer extends AbstractAnnotationConfigDispatcherServletInitializer {

	@Override
	protected Class<?>[] getRootConfigClasses() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected Class<?> [] getServletConfigClasses() {
		// TODO Auto-generated method stub
		return new Class[] {MyConfig.class};
	}

	@Override
	protected String[] getServletMappings() {  //naming dispatcher selvert a name as "/" s o that wt ever url called it goes to DS then maps it
		// TODO Auto-generated method stub
		return new String[] {"/"};
	}
	
}
