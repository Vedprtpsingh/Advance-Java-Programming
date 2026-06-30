package com.example.crud.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.crud.entity.Student;
import com.example.crud.repo.StudentRepo;

@Controller
public class StudentController {

    @Autowired
    StudentRepo repo;

    @GetMapping("/")
    public String home() {
        return "home";
    }

    @GetMapping("/add")
    public String add() {
        return "add";
    }

    @PostMapping("/save")
    public String save(Student s) {
        repo.save(s);
        return "redirect:/view";
    }

    @GetMapping("/view")
    public String view(Model m) {
        m.addAttribute("list", repo.findAll());
        return "view";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam Integer id) {
        repo.deleteById(id);
        return "redirect:/view";
    }

    @GetMapping("/edit")
    public String edit(@RequestParam Integer id, Model m) {
        m.addAttribute("student", repo.findById(id).get());
        return "edit";
    }

    @PostMapping("/update")
    public String update(Student s) {
        repo.save(s);
        return "redirect:/view";
    }
}
