package com.feedback.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.feedback.model.User;
import com.feedback.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@Controller
public class AuthController 
{
	@Autowired
	private UserService userService;
	
	@GetMapping("/register")
	public String registerPage(Model model)
	{
		User user = new User();
		model.addAttribute("user", user);
		return "register";
	}
	
	@PostMapping("/save")
	public String register(@ModelAttribute("user") User user) 
	{
		userService.register(user);
		
		return "redirect:/login";
	}
	
	@GetMapping("/login")
	public String loginPage()
	{
		return "login";
	}
	
	
	
	
}
