package com.ved.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.ved.dao.StudentDAO;
import com.ved.model.Student;

@Controller
public class StudentController {

	private StudentDAO studentDAO;

	public void setStudentDAO(StudentDAO studentDAO) {
		this.studentDAO = studentDAO;
	}

	@GetMapping("/register")
	public String showForm() {
		return "register";
	}

	@PostMapping("/save")
	public String saveStudent(@ModelAttribute Student student, Model model) {

		studentDAO.save(student);

		model.addAttribute("msg", "Student Registered Successfully");

		return "success";
	}

	@GetMapping("/view")
	public String viewStudents(Model model) {

		List<Student> students = studentDAO.getAllStudents();

		model.addAttribute("studentss", students);

		return "viewstudents";
	}


}