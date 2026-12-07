package com.clinic.academicbridgedemo.services;

import com.clinic.academicbridgedemo.Domain.Field;
import com.clinic.academicbridgedemo.Domain.LearningHub;
import com.clinic.academicbridgedemo.Domain.Mentor;
import com.clinic.academicbridgedemo.Repo.FieldRepository;
import com.clinic.academicbridgedemo.Repo.LearningHubRepository;
import com.clinic.academicbridgedemo.Repo.MentorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class MentorService {
    @Autowired
    private MentorRepository mentorRepository;
    @Autowired
    private FieldRepository fieldRepository;
    @Autowired
    private LearningHubRepository learningHubRepository;

    public String saveMentor(Mentor mentor) {
        mentorRepository.save(mentor);
        return "Mentor saved successfully";
    }

    public List<Mentor> getAllMentors() {
        return mentorRepository.findAll();
    }

    // C1
    public List<Mentor> getMentorByFields(String name) {
        return mentorRepository.findByFieldNameIgnoreCase(name);
    }

    public Optional<Mentor> getMentorById(UUID id) {
        return mentorRepository.findById(id);
    }

    public String updateMentor(UUID id, Mentor updated) {
        Optional<Mentor> found = mentorRepository.findById(id);
        if (found.isEmpty()) {
            return "The mentor with that id does not exist";
        }
        Mentor mentor = found.get();
        mentor.setFirstName(updated.getFirstName());
        mentor.setLastName(updated.getLastName());
        mentor.setCompany(updated.getCompany());
        mentor.setLearningHub(updated.getLearningHub());
        mentor.setFields(updated.getFields());
        mentorRepository.save(mentor);
        return "Mentor updated successfully";
    }

    public String deleteMentor(UUID id) {
        if (!mentorRepository.existsById(id)) {
            return "The mentor with that id does not exist";
        }
        mentorRepository.deleteById(id);
        return "Mentor deleted successfully";
    }

    // D3: add one field, keep the existing ones, save the owner (Mentor)
    @Transactional
    public String addField(UUID mentorId, UUID fieldId) {
        Optional<Mentor> foundMentor = mentorRepository.findById(mentorId);
        if (foundMentor.isEmpty()) {
            return "The mentor with that id does not exist";
        }
        Optional<Field> foundField = fieldRepository.findById(fieldId);
        if (foundField.isEmpty()) {
            return "That field does not exist";
        }
        Mentor mentor = foundMentor.get();
        Field field = foundField.get();
        if (mentor.getFields() == null) {
            mentor.setFields(new ArrayList<>());
        }
        if (mentor.getFields().contains(field)) {
            return "The mentor already has that field";
        }
        mentor.getFields().add(field);
        mentorRepository.save(mentor);
        return "Field added to the mentor";
    }

    // D4: move a mentor to another learning hub
    public String moveMentor(UUID mentorId, int hubNumber) {
        Optional<Mentor> foundMentor = mentorRepository.findById(mentorId);
        if (foundMentor.isEmpty()) {
            return "The mentor with that id does not exist";
        }
        Optional<LearningHub> foundHub = learningHubRepository.findByHubNumber(hubNumber);
        if (foundHub.isEmpty()) {
            return "The learning hub with that hubNumber does not exist";
        }
        LearningHub learningHub = foundHub.get();
        if (mentorRepository.existsByLearningHubAndIdNot(learningHub, mentorId)) {
            return "That learning hub is taken by another mentor";
        }
        Mentor mentor = foundMentor.get();
        mentor.setLearningHub(learningHub);
        mentorRepository.save(mentor);
        return "Learning hub changed successfully";
    }
}
