package se.arezoo.resenarsportal.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.arezoo.resenarsportal.model.Feedback;
import se.arezoo.resenarsportal.repository.FeedbackRepository;

import java.util.List;

@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {

    private final FeedbackRepository repository;

    public FeedbackController(FeedbackRepository repository) {
        this.repository = repository;
    }

    // Resenär skickar in feedback
    @PostMapping
    public ResponseEntity<Feedback> skapa(@Valid @RequestBody Feedback feedback) {
        feedback.setId(null);
        Feedback sparad = repository.save(feedback);
        return ResponseEntity.status(HttpStatus.CREATED).body(sparad);
    }

    // Hämta all feedback
    @GetMapping
    public List<Feedback> hamtaAlla() {
        return repository.findAll();
    }

    // Hämta en feedback med id
    @GetMapping("/{id}")
    public ResponseEntity<Feedback> hamtaEn(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
