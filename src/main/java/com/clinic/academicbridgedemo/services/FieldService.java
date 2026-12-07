package com.clinic.academicbridgedemo.services;

import com.clinic.academicbridgedemo.Domain.Field;
import com.clinic.academicbridgedemo.Repo.FieldRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class FieldService {
    @Autowired
    private FieldRepository fieldRepository;

    public String saveField(Field field) {
        fieldRepository.save(field);
        return "Field saved successfully";
    }

    public List<Field> getFields() {
        return fieldRepository.findAll();
    }

    public Optional<Field> getFieldById(UUID id) {
        return fieldRepository.findById(id);
    }

    // C3
    public List<Field> getFreeFields() {
        return fieldRepository.findFreeFields();
    }

    public String updateField(UUID id, Field update) {
        Optional<Field> found = fieldRepository.findById(id);
        if (found.isEmpty()) {
            return "The field with that id does not exist";
        }
        Field field = found.get();
        field.setName(update.getName());
        fieldRepository.save(field);
        return "Field updated successfully";
    }

    public String deleteField(UUID id) {
        if (!fieldRepository.existsById(id)) {
            return "The field with that id does not exist";
        }
        fieldRepository.deleteById(id);
        return "Field deleted successfully";
    }
}
