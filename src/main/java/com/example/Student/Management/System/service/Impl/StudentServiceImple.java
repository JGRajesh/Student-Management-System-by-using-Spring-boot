package com.example.Student.Management.System.service.Impl;

import java.util.List;


import org.springframework.stereotype.Service;

import com.example.Student.Management.System.entity.student;
import com.example.Student.Management.System.repository.StudentRepositery;
import com.example.Student.Management.System.service.StudentService;


@Service
public class StudentServiceImple implements StudentService{

	
	private StudentRepositery studentrepositery;
	
	
	
	public StudentServiceImple(StudentRepositery studentrepositery) {
		super();
		this.studentrepositery = studentrepositery;
	}



	@Override
	public List<student> getAllStudent() {
		
		return studentrepositery.findAll();
	}



	@Override
	public student savestudent(student student) {
		
		return studentrepositery.save(student);
	}



	@Override
	public student getStudentById(Long id) {
		
		return studentrepositery.findById(id).get();
	}



	@Override
	public student updateStudent(student student) {
		
		return studentrepositery.save(student);
	}



	@Override
	public void deleteStudentById(Long id) {
		studentrepositery.deleteById(id);
		
	}



	



	



	



	
}
