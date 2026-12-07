package com.clinic.academicbridgedemo.Controllers;

import com.clinic.academicbridgedemo.Domain.MentorshipSession;
import com.clinic.academicbridgedemo.Domain.SessionStatus;
import com.clinic.academicbridgedemo.services.MentorshipSessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/mentorship-sessions")
public class MentorshipSessionController {
    @Autowired
    private MentorshipSessionService mentorshipSessionService;

    // A2 + D1
    @PostMapping("/save")
    public ResponseEntity<String> saveMentorshipSession(@RequestBody MentorshipSession mentorshipSession) {
        String message = mentorshipSessionService.saveMentorshipSession(mentorshipSession);
        if (message.equals("Mentorship session saved successfully")) {
            return ResponseEntity.status(HttpStatus.CREATED).body(message);
        } else if (message.equals("Mentorship session date cannot be in the past")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(message);
        } else {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(message);
        }
    }

    @GetMapping("/all")
    public List<MentorshipSession> getMentorshipSessions() {
        return mentorshipSessionService.getMentorshipSessions();
    }

    // B2
    @GetMapping("/by-status")
    public List<MentorshipSession> getMentorshipSessionsByStatus(@RequestParam SessionStatus status) {
        return mentorshipSessionService.getMentorshipSessionsByStatus(status);
    }

    // B3: Strings are parsed into LocalDate here in the controller
    @GetMapping("/between")
    public List<MentorshipSession> getMentorshipSessionsBetween(@RequestParam String start, @RequestParam String end) {
        LocalDate startDate = LocalDate.parse(start);
        LocalDate endDate = LocalDate.parse(end);
        return mentorshipSessionService.getMentorshipSessionsBetween(startDate, endDate);
    }

    // F1
    @GetMapping("/stats/by-status")
    public List<Object[]> getStatsByStatus() {
        return mentorshipSessionService.getStatsByStatus();
    }

    // Bonus: page by page, e.g. /page?page=0&size=5&sort=sessionDate,desc
    @GetMapping("/page")
    public Page<MentorshipSession> getMentorshipSessionsPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "sessionDate,desc") String sort) {
        String[] parts = sort.split(",");
        Sort.Direction direction = Sort.Direction.ASC;
        if (parts.length > 1 && parts[1].equalsIgnoreCase("desc")) {
            direction = Sort.Direction.DESC;
        }
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, parts[0]));
        return mentorshipSessionService.getMentorshipSessionsPage(pageable);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> getMentorshipSessionById(@PathVariable UUID id) {
        Optional<MentorshipSession> session = mentorshipSessionService.getMentorshipSessionById(id);
        if (session.isPresent()) {
            return ResponseEntity.ok(session.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The mentorship session with that id does not exist");
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateMentorshipSession(@PathVariable UUID id, @RequestBody MentorshipSession mentorshipSession) {
        String message = mentorshipSessionService.updateMentorshipSession(id, mentorshipSession);
        if (message.equals("Mentorship session updated successfully")) {
            return ResponseEntity.status(HttpStatus.OK).body(message);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
    }

    // E3 (modified delete)
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteMentorshipSession(@PathVariable UUID id) {
        String message = mentorshipSessionService.deleteMentorshipSession(id);
        if (message.equals("Mentorship session deleted successfully")) {
            return ResponseEntity.status(HttpStatus.OK).body(message);
        } else if (message.equals("That mentorship session has feedback entries, delete them first")) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(message);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
    }

    // D2
    @PatchMapping("/{id}/status")
    public ResponseEntity<String> changeStatus(@PathVariable UUID id, @RequestParam SessionStatus status) {
        String message = mentorshipSessionService.updateStatus(id, status);
        if (message.equals("Mentorship session status updated successfully")) {
            return ResponseEntity.status(HttpStatus.OK).body(message);
        } else if (message.startsWith("Cannot change status from")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(message);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
    }

    // F2
    @PatchMapping("/cancel-day")
    public ResponseEntity<String> cancelDay(@RequestParam UUID mentorId, @RequestParam String date) {
        LocalDate sessionDate = LocalDate.parse(date);
        String message = mentorshipSessionService.cancelSessions(mentorId, sessionDate);
        if (message.endsWith("mentorship sessions cancelled")) {
            return ResponseEntity.status(HttpStatus.OK).body(message);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
    }
}
