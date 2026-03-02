package com.feedback.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.feedback.model.Feedback;
import com.feedback.service.FeedbackService;

@Controller
@RequestMapping("/admin")
public class AdminController 
{
	@Autowired
	private FeedbackService feedbackService;
	
	@GetMapping("/dashboard")
	public String adminPage(Model model)
	{
		model.addAttribute("list", feedbackService.getAllFeedback());
		return "Admin_Dashboard";
	}
	
	 @GetMapping("/update/{id}")
	    public String updatePage(@PathVariable Long id, Model model)
	    {
	    	Feedback feedback = feedbackService.getById(id).orElseThrow();
	    	model.addAttribute("feedback", feedback);
	    	return "Update_Feedback";
	    	
	    }
	 
	 @PostMapping("/update")
	 public String updateFeedback(@ModelAttribute Feedback feedback)
	 {
		 feedback.setDate(LocalDate.now());
		 feedbackService.saveFeedback(feedback);
		 
		 return "redirect:/admin/dashboard";
	 }
	 
	 @GetMapping("/delete/{id}")
	 public String deleteFeedback(@PathVariable Long id)
	 {
		 feedbackService.deleteFeedbackByid(id);
		 return  "redirect:/admin/dashboard";
	 }
}
