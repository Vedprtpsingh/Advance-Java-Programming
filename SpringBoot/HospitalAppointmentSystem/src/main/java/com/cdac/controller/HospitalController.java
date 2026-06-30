package com.cdac.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class HospitalController {

    @GetMapping("/")
    public String home(){
        return "home";
    }
}
