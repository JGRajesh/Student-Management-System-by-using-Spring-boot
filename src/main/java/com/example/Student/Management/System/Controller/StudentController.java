package com.example.Student.Management.System.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.Student.Management.System.entity.student;
import com.example.Student.Management.System.service.StudentService;

@Controller
public class StudentController {

	private StudentService studentservice;

	public StudentController(StudentService studentservice) {
		super();
		this.studentservice = studentservice;
	}

//	handle method to handle list student add return model & view

	@GetMapping("/students")
	public String listStudent(Model model) {
		model.addAttribute("students", studentservice.getAllStudent());
		return "students";

	}

	@GetMapping("/students/new")
	public String Addstudent(Model model){
	student student=new student();
	model.addAttribute("student", student);
	return "created_form";
	}
	
	
	
	

	@PostMapping("/students")
	public String SaveStudent(@ModelAttribute("student") student student)
	{
		studentservice.savestudent(student);
		return "redirect:/students";
	}
	
	
	
	
	@GetMapping("/students/edit/{id}")
	public String editStudentForm(@PathVariable Long id,Model model)
	{
		model.addAttribute("student", studentservice.getStudentById(id));
		return "edit_Form";
	}
	
	@PostMapping("/students/{id}")
	public String updateStudent( @PathVariable Long id,@ModelAttribute("student") student student,Model model)
	{
		student existingStudent=studentservice.getStudentById(id);
		existingStudent.setId(id);
		existingStudent.setFirstName(student.getFirstName());
		existingStudent.setLastName(student.getLastName());
		existingStudent.setEmail(student.getEmail());
		
		studentservice.updateStudent(existingStudent);
		return "redirect:/students";
		
	}
	
	@GetMapping("/students/{id}")
	public String deleteStudent(@PathVariable Long id)
	{
		studentservice.deleteStudentById(id);
		return "redirect:/students";
	}

}
