package com.clinic.academicbridgedemo.services;

import com.clinic.academicbridgedemo.Domain.Feedback;
import com.clinic.academicbridgedemo.Domain.MentorshipSession;
import com.clinic.academicbridgedemo.Domain.SessionStatus;
import com.clinic.academicbridgedemo.Repo.FeedbackRepository;
import com.clinic.academicbridgedemo.Repo.MentorshipSessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class FeedbackService {
    @Autowired
    private FeedbackRepository feedbackRepository;
    @Autowired
    private MentorshipSessionRepository mentorshipSessionRepository;

    // E1
    public String saveFeedback(UUID mentorshipSessionId, Feedback feedback) {
        Optional<MentorshipSession> found = mentorshipSessionRepository.findById(mentorshipSessionId);
        if (found.isEmpty()) {
            return "The mentorship session with that id does not exist";
        }
        MentorshipSession mentorshipSession = found.get();
        if (mentorshipSession.getStatus() != SessionStatus.HELD) {
            return "Feedback entries are only for HELD mentorship sessions";
        }
        feedback.setGivenDate(LocalDate.now());
        feedback.setMentorshipSession(mentorshipSession);
        feedbackRepository.save(feedback);
        return "Feedback saved successfully";
    }

    public List<Feedback> getAllFeedback() {
        return feedbackRepository.findAll();
    }

    public Optional<Feedback> getFeedbackById(UUID id) {
        return feedbackRepository.findById(id);
    }

    // E2
    public List<Feedback> getFeedbackHistory(String regNumber) {
        return feedbackRepository.findHistoryByRegNumber(regNumber);
    }

    public String updateFeedback(UUID id, Feedback update) {
        Optional<Feedback> found = feedbackRepository.findById(id);
        if (found.isEmpty()) {
            return "The feedback with that id does not exist";
        }
        Feedback feedback = found.get();
        feedback.setSkillAssessed(update.getSkillAssessed());
        feedback.setComment(update.getComment());
        feedback.setScore(update.getScore());
        feedbackRepository.save(feedback);
        return "Feedback updated successfully";
    }

    // E3
    public String deleteFeedback(UUID id) {
        if (!feedbackRepository.existsById(id)) {
            return "The feedback with that id does not exist";
        }
        feedbackRepository.deleteById(id);
        return "Feedback deleted successfully";
    }
}
