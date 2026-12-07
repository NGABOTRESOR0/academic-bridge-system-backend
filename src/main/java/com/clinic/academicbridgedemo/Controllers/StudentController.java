package com.clinic.academicbridgedemo.Controllers;

import com.clinic.academicbridgedemo.Domain.Student;
import com.clinic.academicbridgedemo.services.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @PostMapping("/save")
    public ResponseEntity<String> saveStudent(@RequestBody Student student) {
        String message = studentService.saveStudent(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(message);
    }

    @GetMapping("/all")
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    // B1
    @GetMapping("/by-last-name")
    public List<Student> getStudentsByLastName(@RequestParam String lastName) {
        return studentService.getStudentsByLastName(lastName);
    }

    // C4
    @GetMapping("/of-mentor/{mentorId}")
    public ResponseEntity<Object> getStudentsOfMentor(@PathVariable UUID mentorId) {
        Optional<List<Student>> students = studentService.findStudentsByMentor(mentorId);
        if (students.isPresent()) {
            return ResponseEntity.ok(students.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The mentor with that id does not exist");
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> getStudentById(@PathVariable UUID id) {
        Optional<Student> student = studentService.getStudentById(id);
        if (student.isPresent()) {
            return ResponseEntity.ok(student.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The student with that id does not exist");
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateStudent(@PathVariable UUID id, @RequestBody Student updated) {
        String message = studentService.updateStudent(id, updated);
        if (message.equals("Student updated successfully")) {
            return ResponseEntity.status(HttpStatus.OK).body(message);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable UUID id) {
        String message = studentService.deleteStudent(id);
        if (message.equals("Student deleted successfully")) {
            return ResponseEntity.status(HttpStatus.OK).body(message);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
    }
}
