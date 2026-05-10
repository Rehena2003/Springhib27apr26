package com.nms.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nms.entity.Student;
import com.nms.repository.StudentRepository;

@RestController
@RequestMapping("/students")
public class StudentController {
	
	@Autowired
	private StudentRepository studentRepository;
	
	@GetMapping
	public List<Student> getAllStudents() {
		return (List<Student>) studentRepository.findAll();
		
	}
	
	@GetMapping("/{id}")
    public Optional<Student> getStudentById(@PathVariable Long id) {
    	Optional<Student> student = studentRepository.findById(id);
		
    	return Optional.ofNullable(student.orElse(null));
	}
	
	@PostMapping
	public Student saveStudent(@RequestBody Student student) {
	    return studentRepository.save(student);
	}
	
	
	
	

}
