package com.lpu.employeeApp.Exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionalHandler {
	
	@ExceptionHandler(ArithmeticException.class)
	public Map<String, String> handleArithmeticExcep(ArithmeticException excep){
		Map<String, String> map = new HashMap<String, String>();
		map.put("Error", excep.getMessage());
		return map;
	}
	
	@ExceptionHandler(AgeInvalidException.class)
	public Map<String, String> handleCompanyNotFoundExcep(AgeInvalidException excep){
		Map<String, String> map = new HashMap<String, String>();
		map.put("Error", excep.getMessage());
		return map;
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public Map<String, String> handleMethodArgumentNotValidExcep(MethodArgumentNotValidException excep){
		Map<String, String> map = new HashMap<String, String>();
		
		excep.getBindingResult().getFieldErrors().forEach(error -> map.put(error.getField(), error.getDefaultMessage()));
		
		return map;
	}
	
//	@ExceptionHandler(Exception.class)
//	public Map<String, String> handleAllException(Exception excep){
//		Map<String, String> map = new HashMap<String, String>();
//		
//		map.put("error", excep.getMessage());
//		
//		return map;
//	}  dont use this
}