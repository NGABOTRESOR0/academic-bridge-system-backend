package com.clinic.academicbridgedemo.Controllers;

import com.clinic.academicbridgedemo.Domain.Field;
import com.clinic.academicbridgedemo.services.FieldService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/fields")
public class FieldController {
    @Autowired
    private FieldService fieldService;

    @PostMapping("/save")
    public ResponseEntity<String> saveField(@RequestBody Field field) {
        String message = fieldService.saveField(field);
        return ResponseEntity.status(HttpStatus.CREATED).body(message);
    }

    @GetMapping("/all")
    public List<Field> getFields() {
        return fieldService.getFields();
    }

    // C3
    @GetMapping("/unused")
    public List<Field> getFreeFields() {
        return fieldService.getFreeFields();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> getFieldById(@PathVariable UUID id) {
        Optional<Field> field = fieldService.getFieldById(id);
        if (field.isPresent()) {
            return ResponseEntity.ok(field.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The field with that id does not exist");
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateField(@PathVariable UUID id, @RequestBody Field field) {
        String message = fieldService.updateField(id, field);
        if (message.equals("Field updated successfully")) {
            return ResponseEntity.status(HttpStatus.OK).body(message);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteField(@PathVariable UUID id) {
        String message = fieldService.deleteField(id);
        if (message.equals("Field deleted successfully")) {
            return ResponseEntity.status(HttpStatus.OK).body(message);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
    }
}
