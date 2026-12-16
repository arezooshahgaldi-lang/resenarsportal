package se.arezoo.resenarsportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.arezoo.resenarsportal.model.Feedback;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
}