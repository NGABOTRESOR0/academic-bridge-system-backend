package com.clinic.academicbridgedemo.Controllers;

import com.clinic.academicbridgedemo.Domain.Mentor;
import com.clinic.academicbridgedemo.services.MentorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/mentors")
public class MentorController {
    @Autowired
    private MentorService mentorService;

    @PostMapping("/save")
    public ResponseEntity<String> saveMentor(@RequestBody Mentor mentor) {
        String message = mentorService.saveMentor(mentor);
        return ResponseEntity.status(HttpStatus.CREATED).body(message);
    }

    @GetMapping("/all")
    public List<Mentor> getAllMentors() {
        return mentorService.getAllMentors();
    }

    // C1
    @GetMapping("/by-field")
    public List<Mentor> getMentorsByField(@RequestParam String name) {
        return mentorService.getMentorByFields(name);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> getMentorById(@PathVariable UUID id) {
        Optional<Mentor> mentor = mentorService.getMentorById(id);
        if (mentor.isPresent()) {
            return ResponseEntity.ok(mentor.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The mentor with that id does not exist");
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateMentor(@PathVariable UUID id, @RequestBody Mentor updated) {
        String message = mentorService.updateMentor(id, updated);
        if (message.equals("Mentor updated successfully")) {
            return ResponseEntity.status(HttpStatus.OK).body(message);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteMentor(@PathVariable UUID id) {
        String message = mentorService.deleteMentor(id);
        if (message.equals("Mentor deleted successfully")) {
            return ResponseEntity.status(HttpStatus.OK).body(message);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
    }

    // D3
    @PutMapping("/{mentorId}/fields/{fieldId}")
    public ResponseEntity<String> addField(@PathVariable UUID mentorId, @PathVariable UUID fieldId) {
        String message = mentorService.addField(mentorId, fieldId);
        if (message.equals("Field added to the mentor")) {
            return ResponseEntity.status(HttpStatus.OK).body(message);
        } else if (message.equals("The mentor already has that field")) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(message);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
    }

    // D4
    @PatchMapping("/{mentorId}/learning-hub")
    public ResponseEntity<String> moveMentor(@PathVariable UUID mentorId, @RequestParam int hubNumber) {
        String message = mentorService.moveMentor(mentorId, hubNumber);
        if (message.equals("Learning hub changed successfully")) {
            return ResponseEntity.status(HttpStatus.OK).body(message);
        } else if (message.equals("That learning hub is taken by another mentor")) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(message);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
    }
}
