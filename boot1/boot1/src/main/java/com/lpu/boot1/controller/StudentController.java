package com.lpu.boot1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.lpu.boot1.entity.Student;
import com.lpu.boot1.Service.StudentService;

@RestController
public class StudentController {
	
	@Autowired
	private StudentService ss;
	
	@PostMapping("/student")
	public Student save(@RequestBody Student s ) {
		return ss.saveStudent(s);
	}
	
	@GetMapping("/student/{id}")
	public Student fetchById(@PathVariable int id) {
		return ss.findById(id);
	}
	
	@DeleteMapping("student")
	public String delStudent(@RequestBody Student s) {
		ss.deleteStudent(s);
		return "student deleted";
	}
	@PostMapping("/students")
	public List<Student> saveAll(@RequestBody List<Student> ls){
		return ss.saveAll(ls);
	}
	
	@DeleteMapping("/student/{id}")
	public String deleteById(@PathVariable int id) {
		ss.deleteById(id);
		return "student deleted";
	}
	
	
	@GetMapping("/student")
	public List<Student> findall(){
		return ss.findAllStudents();
	}
}