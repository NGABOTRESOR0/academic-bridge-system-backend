package com.clinic.academicbridgedemo.services;

import com.clinic.academicbridgedemo.Domain.Student;
import com.clinic.academicbridgedemo.Repo.MentorRepository;
import com.clinic.academicbridgedemo.Repo.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepo;
    @Autowired
    private MentorRepository mentorRepo;

    public String saveStudent(Student student) {
        studentRepo.save(student);
        return "Student saved successfully";
    }

    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    public Optional<Student> getStudentById(UUID id) {
        return studentRepo.findById(id);
    }

    // B1
    public List<Student> getStudentsByLastName(String lastName) {
        return studentRepo.findByLastNameIgnoreCaseOrderByFirstNameAsc(lastName);
    }

    // C4: empty Optional means the mentor does not exist
    public Optional<List<Student>> findStudentsByMentor(UUID mentorId) {
        if (!mentorRepo.existsById(mentorId)) {
            return Optional.empty();
        }
        return Optional.of(studentRepo.findStudentsByMentor(mentorId));
    }

    public String updateStudent(UUID id, Student updated) {
        Optional<Student> found = studentRepo.findById(id);
        if (found.isEmpty()) {
            return "The student with that id does not exist";
        }
        Student student = found.get();
        student.setFirstName(updated.getFirstName());
        student.setLastName(updated.getLastName());
        student.setEmail(updated.getEmail());
        student.setFaculty(updated.getFaculty());
        student.setRegNumber(updated.getRegNumber());
        studentRepo.save(student);
        return "Student updated successfully";
    }

    public String deleteStudent(UUID id) {
        if (!studentRepo.existsById(id)) {
            return "The student with that id does not exist";
        }
        studentRepo.deleteById(id);
        return "Student deleted successfully";
    }
}
