package com.example.Student.Management.System.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Student.Management.System.entity.student;

public interface StudentRepositery extends JpaRepository<student, Long>  {
	
	
	

}
