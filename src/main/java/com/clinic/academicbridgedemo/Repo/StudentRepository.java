package com.clinic.academicbridgedemo.Repo;

import com.clinic.academicbridgedemo.Domain.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface StudentRepository extends JpaRepository<Student, UUID> {
    // B1 (DERIVED)
    List<Student> findByLastNameIgnoreCaseOrderByFirstNameAsc(String lastName);

    // C4 (JPQL): students having at least one session with this mentor, each listed once
    @Query("SELECT DISTINCT s FROM MentorshipSession ms JOIN ms.student s WHERE ms.mentor.id = :mentorId")
    List<Student> findStudentsByMentor(@Param("mentorId") UUID mentorId);
}
