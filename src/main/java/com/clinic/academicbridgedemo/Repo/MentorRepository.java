package com.clinic.academicbridgedemo.Repo;

import com.clinic.academicbridgedemo.Domain.LearningHub;
import com.clinic.academicbridgedemo.Domain.Mentor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface MentorRepository extends JpaRepository<Mentor, UUID> {
    // C1 (JPQL): JOIN on the fields collection, case-insensitive match
    @Query("SELECT DISTINCT m FROM Mentor m JOIN m.fields f WHERE LOWER(f.name) LIKE LOWER(CONCAT('%', :fieldName, '%'))")
    List<Mentor> findByFieldNameIgnoreCase(@Param("fieldName") String fieldName);

    // D4 (DERIVED): is the hub already taken by a different mentor?
    boolean existsByLearningHubAndIdNot(LearningHub learningHub, UUID id);
}
