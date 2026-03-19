package com.lpu.boot1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lpu.boot1.entity.Student;

@RestController
@RequestMapping("/example")
public class MyController {
	@GetMapping("/hi") //url -> http://localhost:8080/hi
	public String takeReq() {
		return "byeeeee";
	}
	@GetMapping("/takeData") //url -> http://localhost:8080/takeData?id=102&name=poori
	public String takedata(@RequestParam int id, @RequestParam String name) {
		return "id "+id+" name "+name;
	}
	
	
	@GetMapping("/takeData2/{id}") //url -> http://localhost:8080/takeData2/101
	public String takeData2(@PathVariable int id) {
		return "id=" + id;
	}
	
	@GetMapping("/takeData3/{id}/{name}") //url -> http://localhost:8080/takeData3/101/poori
	public String takeData3(@PathVariable int id, @PathVariable String name) {
		return "id=" + id + " name="+ name;
	}
	
	@GetMapping("/student/{sId}/college/{cId}") //url -> http://localhost:8080/student/55/college/88
	public String takeData4(@PathVariable int sId, @PathVariable int cId) {
		return sId + " " + cId;
	}
	@GetMapping("/takeData5") //url -> http://localhost:8080/student/55/college/88
	public String takeData5(@RequestHeader int id, @RequestHeader String name) {
		return id + " " + name;
	}
	
	@GetMapping("/student")
	public String getStudent(@RequestBody Student s) {
		System.out.println(s.getId() + " " + s.getName());
		return s.getId() + " is received";
	}
}