package com.example.Student.Management.System.service;

import java.util.List;



import com.example.Student.Management.System.entity.student;

public interface StudentService {
	List<student> getAllStudent();
	
	student savestudent(student student);
	
	student getStudentById(Long id);
	
	student updateStudent(student student);

	void deleteStudentById(Long id);
	

	

}
