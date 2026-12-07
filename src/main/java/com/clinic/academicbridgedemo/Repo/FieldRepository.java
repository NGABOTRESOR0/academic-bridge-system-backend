package com.clinic.academicbridgedemo.Repo;

import com.clinic.academicbridgedemo.Domain.Field;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface FieldRepository extends JpaRepository<Field, UUID> {
    // C3 (JPQL): fields that no mentor holds
    @Query("SELECT f FROM Field f WHERE f.mentors IS EMPTY")
    List<Field> findFreeFields();
}
