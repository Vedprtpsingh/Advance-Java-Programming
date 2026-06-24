package com.ved.controller;

import java.util.ArrayList;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ved.model.Student;

@Controller
public class ServiceController {
	@PostMapping("loginform")
	public String LoginValidation(@RequestParam("username") String username, @RequestParam("password") String password,
			Model model) {
		if (username.equals("ved") && password.equals("123")) {
			return "addStudent";
		}
		return "error";
	}

	ArrayList<Student> al = new ArrayList<>();

	@PostMapping("addAStudent")
	public String aStudentAdd(@RequestParam("rn") String srn, @RequestParam("sname") String sName,
			@RequestParam("course") String scourse, Model model) {
		Student student = new Student(srn, sName, scourse);
		al.add(student);
		model.addAttribute("msg", "Student added successfully!");
		return "addStudent";
	}
	@GetMapping("/addStudentAgain")
	public String aadStudentagain(Model model) {
		return "addStudent";
	}

	@GetMapping("/viewAllStudent")
	public String viewStudents(Model model) {
		model.addAttribute("students", al);
		return "viewStudent";
	}
}
