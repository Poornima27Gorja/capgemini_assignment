package com.lpu.boot1.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


//@RequestMapping("/lpu")//used to give common url starting
@RestController
@RequestMapping("/lpu")
public class lpuController {
	
	
	@RequestMapping("/com")
	public String reqCom() {
		return "Common method";
	}
	@PostMapping("/student")
	public String reqStudent() {
		return "good morning";
	}
	
	@PostMapping("/trainer")
	public String reqtrainer() {
		return " good morning students ";
	}
	
	@PostMapping("/security")
	public String reqsecurity() {
		return "good morning sir ";
	}
}
