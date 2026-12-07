package com.clinic.academicbridgedemo.services;

import com.clinic.academicbridgedemo.Domain.MentorshipSession;
import com.clinic.academicbridgedemo.Domain.SessionStatus;
import com.clinic.academicbridgedemo.Repo.FeedbackRepository;
import com.clinic.academicbridgedemo.Repo.MentorRepository;
import com.clinic.academicbridgedemo.Repo.MentorshipSessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class MentorshipSessionService {
    @Autowired
    private MentorshipSessionRepository mentorshipSessionRepository;
    @Autowired
    private FeedbackRepository feedbackRepository;
    @Autowired
    private MentorRepository mentorRepository;

    // D1: safe saving
    public String saveMentorshipSession(MentorshipSession mentorshipSession) {
        if (mentorshipSession.getSessionDate().isBefore(LocalDate.now())) {
            return "Mentorship session date cannot be in the past";
        }
        if (mentorshipSessionRepository.existsByMentorIdAndSessionDateAndStatusNot(
                mentorshipSession.getMentor().getId(), mentorshipSession.getSessionDate(), SessionStatus.DECLINED)) {
            return "Mentor already has a session on that date";
        }
        mentorshipSession.setStatus(SessionStatus.REQUESTED);
        mentorshipSessionRepository.save(mentorshipSession);
        return "Mentorship session saved successfully";
    }

    public List<MentorshipSession> getMentorshipSessions() {
        return mentorshipSessionRepository.findAll();
    }

    public Optional<MentorshipSession> getMentorshipSessionById(UUID id) {
        return mentorshipSessionRepository.findById(id);
    }

    // B2
    public List<MentorshipSession> getMentorshipSessionsByStatus(SessionStatus status) {
        return mentorshipSessionRepository.findByStatusOrderBySessionDateAsc(status);
    }

    // B3
    public List<MentorshipSession> getMentorshipSessionsBetween(LocalDate start, LocalDate end) {
        return mentorshipSessionRepository.findBySessionDateBetweenOrderBySessionDateAsc(start, end);
    }

    // PUT update: the status is NOT changed here, only through updateStatus (D2)
    public String updateMentorshipSession(UUID id, MentorshipSession update) {
        Optional<MentorshipSession> found = mentorshipSessionRepository.findById(id);
        if (found.isEmpty()) {
            return "The mentorship session with that id does not exist";
        }
        MentorshipSession mentorshipSession = found.get();
        mentorshipSession.setSessionDate(update.getSessionDate());
        mentorshipSession.setTopic(update.getTopic());
        mentorshipSession.setStudent(update.getStudent());
        mentorshipSession.setMentor(update.getMentor());
        mentorshipSessionRepository.save(mentorshipSession);
        return "Mentorship session updated successfully";
    }

    // E3: protect sessions that have feedback entries
    public String deleteMentorshipSession(UUID id) {
        Optional<MentorshipSession> found = mentorshipSessionRepository.findById(id);
        if (found.isEmpty()) {
            return "The mentorship session with that id does not exist";
        }
        if (feedbackRepository.existsByMentorshipSession(found.get())) {
            return "That mentorship session has feedback entries, delete them first";
        }
        mentorshipSessionRepository.deleteById(id);
        return "Mentorship session deleted successfully";
    }

    // D2: allowed moves only
    public boolean isAllowed(SessionStatus oldStatus, SessionStatus newStatus) {
        if (oldStatus == SessionStatus.REQUESTED) {
            return newStatus == SessionStatus.ACCEPTED || newStatus == SessionStatus.DECLINED;
        }
        if (oldStatus == SessionStatus.ACCEPTED) {
            return newStatus == SessionStatus.HELD || newStatus == SessionStatus.DECLINED;
        }
        return false; // HELD and DECLINED are final
    }

    public String updateStatus(UUID id, SessionStatus newStatus) {
        Optional<MentorshipSession> found = mentorshipSessionRepository.findById(id);
        if (found.isEmpty()) {
            return "The mentorship session with that id does not exist";
        }
        MentorshipSession mentorshipSession = found.get();
        SessionStatus current = mentorshipSession.getStatus();
        if (!isAllowed(current, newStatus)) {
            return "Cannot change status from " + current + " to " + newStatus;
        }
        mentorshipSession.setStatus(newStatus);
        mentorshipSessionRepository.save(mentorshipSession);
        return "Mentorship session status updated successfully";
    }

    // F1
    public List<Object[]> getStatsByStatus() {
        return mentorshipSessionRepository.countSessionsByStatus();
    }

    // F2
    @Transactional
    public String cancelSessions(UUID mentorId, LocalDate date) {
        if (!mentorRepository.existsById(mentorId)) {
            return "The mentor with that id does not exist";
        }
        int cancelled = mentorshipSessionRepository.declineByMentorAndDateExceptHeld(mentorId, date);
        return cancelled + " mentorship sessions cancelled";
    }

    // Bonus: paging
    public Page<MentorshipSession> getMentorshipSessionsPage(Pageable pageable) {
        return mentorshipSessionRepository.findAll(pageable);
    }
}
