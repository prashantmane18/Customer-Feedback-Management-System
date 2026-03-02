package com.feedback.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.feedback.model.Feedback;
import com.feedback.model.User;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Long>
{
	Feedback findByUser(User user);
}
