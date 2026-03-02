package com.feedback.controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.feedback.model.Feedback;
import com.feedback.model.User;
import com.feedback.service.FeedbackService;
import com.feedback.service.UserService;

@Controller
@RequestMapping("/user")
public class UserController 
{
	@Autowired
	private UserService userService;
	
	@Autowired
	private FeedbackService feedbackService;
	
	@GetMapping("/dashboard")
	public String userDashboard(Authentication auth,Model model)
	{
		User user = userService.findByUsername(auth.getName()).orElseThrow();
		Feedback feedback = feedbackService.getFeedbackByUser(user);
		
		 if (feedback == null) {
		        feedback = new Feedback();   
		    }
		model.addAttribute("feedback", feedback);
		
		return "User_Dashboard";
	}
	
	@PostMapping("/saveFeedback")
	public String saveFeedback(@ModelAttribute("feedback") Feedback feedback, Authentication auth)
	{
		User user = userService.findByUsername(auth.getName()).orElseThrow();
		
		feedback.setUser(user);
		feedback.setDate(LocalDate.now());
		feedbackService.saveFeedback(feedback);
		return "redirect:/user/dashboard";
	}
	
	
	
}
