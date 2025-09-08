package com.basic.demo_spbootapp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.basic.demo_spbootapp.model.Student;
import com.basic.demo_spbootapp.service.StudentService;

@RestController
@RequestMapping("/api/Student")
public class StudentController {
	
	
	private StudentService studentService;
	//we need to send to service layer so we are creating service variable 
	
	public StudentController(StudentService studentService) {//it is constructor
		super();
		this.studentService = studentService;
	}


	@PostMapping//uesd for save and login operations 
	public Student saveStudent(@RequestBody Student model)//will take student obj from student
	{
		//@requsetbody is for fetching json body convert it to java
		//if u dont give that it will store null values
		return studentService.saveStudent(model);//sends to service layer
	}
	@GetMapping
	public List<Student> getAll()
	{
		return studentService.getAll();
	}
	

}
