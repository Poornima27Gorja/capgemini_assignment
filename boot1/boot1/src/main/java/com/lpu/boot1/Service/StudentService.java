package com.lpu.boot1.Service;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lpu.boot1.entity.Student;
import com.lpu.boot1.repository.StudentRepository;


@Service
public class StudentService {
	private StudentRepository re;
	
	@Autowired
	public StudentService(StudentRepository re) {
		super();
		this.re = re;
	}
	
	public StudentService() {
		super();
	}

	public Student saveStudent(Student s) {
		return re.save(s);
	}
	
	public Student findById(int id) {
//		Optional<Student> op = re.findById(id);
//		if(op.isPresent()) {
//			return op.get();
//		}
//		return null;
		
		return re.findById(id).orElse(null);
	}
	
	public void deleteStudent(Student s) {
		re.delete(s);
	}
	public void deleteById(int id) {
		re.deleteById(id);
	}
	
	public List<Student> saveAll(List<Student> ls){
		return re.saveAll(ls);
	}
	
	public List<Student> findAllStudents(){
		return re.findAll();
	}
}