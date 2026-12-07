package com.clinic.academicbridgedemo.Controllers;

import com.clinic.academicbridgedemo.Domain.LearningHub;
import com.clinic.academicbridgedemo.services.LearningHubService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/learning-hubs")
public class LearninghubController {
    @Autowired
    private LearningHubService learningHubService;

    @PostMapping("/save")
    public ResponseEntity<String> saveLearningHub(@RequestBody LearningHub learningHub) {
        String message = learningHubService.saveLearningHub(learningHub);
        return ResponseEntity.status(HttpStatus.CREATED).body(message);
    }

    @GetMapping("/all")
    public List<LearningHub> getLearningHubs() {
        return learningHubService.getAllLearningHubs();
    }

    // C2
    @GetMapping("/free")
    public List<LearningHub> getFreeLearningHubs() {
        return learningHubService.getUnoccupiedLearningHubs();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> getLearningHubById(@PathVariable UUID id) {
        Optional<LearningHub> learningHub = learningHubService.findById(id);
        if (learningHub.isPresent()) {
            return ResponseEntity.ok(learningHub.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The learning hub with that id does not exist");
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateLearningHub(@PathVariable UUID id, @RequestBody LearningHub update) {
        String message = learningHubService.updateLearningHub(id, update);
        if (message.equals("Learning hub updated successfully")) {
            return ResponseEntity.status(HttpStatus.OK).body(message);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteLearningHub(@PathVariable UUID id) {
        String message = learningHubService.deleteLearningHub(id);
        if (message.equals("Learning hub deleted successfully")) {
            return ResponseEntity.status(HttpStatus.OK).body(message);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
    }
}
