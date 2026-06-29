package com.ved.SpringBoot;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    @GetMapping("/")
    public String heyBoy() {
        return "profile";
    }

    @PostMapping("/welcome")
    public String welcomeBoy(@RequestParam("name") String n, Model model) {

        model.addAttribute("name", n);

        return "welcome";
    }
}