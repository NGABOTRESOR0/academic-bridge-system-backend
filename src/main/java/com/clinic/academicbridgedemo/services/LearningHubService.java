package com.clinic.academicbridgedemo.services;

import com.clinic.academicbridgedemo.Domain.LearningHub;
import com.clinic.academicbridgedemo.Repo.LearningHubRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class LearningHubService {
    @Autowired
    private LearningHubRepository learningHubRepository;

    public String saveLearningHub(LearningHub learningHub) {
        learningHubRepository.save(learningHub);
        return "Learning hub saved successfully";
    }

    public List<LearningHub> getAllLearningHubs() {
        return learningHubRepository.findAll();
    }

    // C2
    public List<LearningHub> getUnoccupiedLearningHubs() {
        return learningHubRepository.findFreeLearningHubs();
    }

    public Optional<LearningHub> findById(UUID id) {
        return learningHubRepository.findById(id);
    }

    public String updateLearningHub(UUID id, LearningHub update) {
        Optional<LearningHub> found = learningHubRepository.findById(id);
        if (found.isEmpty()) {
            return "The learning hub with that id does not exist";
        }
        LearningHub learningHub = found.get();
        learningHub.setName(update.getName());
        learningHub.setHubNumber(update.getHubNumber());
        learningHubRepository.save(learningHub);
        return "Learning hub updated successfully";
    }

    public String deleteLearningHub(UUID id) {
        if (!learningHubRepository.existsById(id)) {
            return "The learning hub with that id does not exist";
        }
        learningHubRepository.deleteById(id);
        return "Learning hub deleted successfully";
    }
}
