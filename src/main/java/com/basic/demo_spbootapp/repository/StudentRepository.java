package com.basic.demo_spbootapp.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.basic.demo_spbootapp.model.Student;

@Repository //represents this class as repository deals with db
public class StudentRepository {
	
	private Map<Long,Student> repo=new HashMap<>();//creating map to store data in db
	

	public Student saveStudent(Student model) {
		
	    repo.put(model.getId(),model);//model contains student id and name
	    //get id mean we are taking id
	    //we are storing in db
		return model;
	}
public List<Student> getAll()
{
	return new ArrayList<Student>(repo.values());
}
}
