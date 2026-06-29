package com.ved.SpringBoot.Controller;


import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.ved.SpringBoot.model.Student;


@Controller
public class StudentController {

    // ArrayList to store students
    List<Student> students = new ArrayList<>();

    // Display registration form
    @GetMapping("/")
    public String showForm(Model model) {

        model.addAttribute("student", new Student());

        return "register";
    }

    // Save student
    @PostMapping("/register")
    public String registerStudent(@ModelAttribute Student student,
                                  Model model) {

        students.add(student);

        model.addAttribute("student", student);

        return "success";
    }

    // Display all students
    @GetMapping("/students")
    public String showStudents(Model model) {

        model.addAttribute("students", students);

        return "students";
    }
}

