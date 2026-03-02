package com.feedback.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedback.model.Feedback;
import com.feedback.model.User;
import com.feedback.repository.FeedbackRepository;

@Service
public class FeedbackService 
{
	@Autowired
	private FeedbackRepository feedbackRepo;
	
	public List<Feedback> getAllFeedback()
	{
		return feedbackRepo.findAll();
	}
	
	public Optional<Feedback> getById(Long id)
	{
		return feedbackRepo.findById(id);
	}
	
	public Feedback saveFeedback(Feedback feedback)
	{
		return feedbackRepo.save(feedback);
	}
	
	public void deleteFeedbackByid(Long id)
	{
		feedbackRepo.deleteById(id);
	}
	
	public Feedback getFeedbackByUser(User user)
	{
		return feedbackRepo.findByUser(user);
	}
	
}
