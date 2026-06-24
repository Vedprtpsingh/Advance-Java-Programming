package com.ved;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class WelcomeController 
{

	@PostMapping("/welcome")
	public String showHello(@RequestParam("name") String name,Model model)
	{
		
		
		model.addAttribute("msg", "welcome  "+name);
		return "hello";
		
	}
	@PostMapping("/login")
	public String chechUser(@RequestParam("username") String username,@RequestParam("password") String password,Model model) {
		if(username.equals("ved") && password.equals("ved123")) {
			return "profile";
		}
		return "You Datils is Incorrect";
	}
		
}
