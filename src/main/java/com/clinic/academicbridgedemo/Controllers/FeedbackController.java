package com.clinic.academicbridgedemo.Controllers;

import com.clinic.academicbridgedemo.Domain.Feedback;
import com.clinic.academicbridgedemo.services.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/feedback-entries")
public class FeedbackController {
    @Autowired
    private FeedbackService feedbackService;

    // E1
    @PostMapping("/save")
    public ResponseEntity<String> saveFeedback(@RequestParam UUID mentorshipSessionId, @RequestBody Feedback feedback) {
        String message = feedbackService.saveFeedback(mentorshipSessionId, feedback);
        if (message.equals("Feedback saved successfully")) {
            return ResponseEntity.status(HttpStatus.CREATED).body(message);
        } else if (message.equals("The mentorship session with that id does not exist")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(message);
        }
    }

    @GetMapping("/all")
    public List<Feedback> getAllFeedback() {
        return feedbackService.getAllFeedback();
    }

    // E2
    @GetMapping("/student/{regNumber}")
    public List<Feedback> getFeedbackHistory(@PathVariable String regNumber) {
        return feedbackService.getFeedbackHistory(regNumber);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> getFeedbackById(@PathVariable UUID id) {
        Optional<Feedback> feedback = feedbackService.getFeedbackById(id);
        if (feedback.isPresent()) {
            return ResponseEntity.ok(feedback.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The feedback with that id does not exist");
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateFeedback(@PathVariable UUID id, @RequestBody Feedback feedback) {
        String message = feedbackService.updateFeedback(id, feedback);
        if (message.equals("Feedback updated successfully")) {
            return ResponseEntity.status(HttpStatus.OK).body(message);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
    }

    // E3
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteFeedback(@PathVariable UUID id) {
        String message = feedbackService.deleteFeedback(id);
        if (message.equals("Feedback deleted successfully")) {
            return ResponseEntity.status(HttpStatus.OK).body(message);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
    }
}
