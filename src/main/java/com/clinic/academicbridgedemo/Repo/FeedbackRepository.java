package com.clinic.academicbridgedemo.Repo;

import com.clinic.academicbridgedemo.Domain.Feedback;
import com.clinic.academicbridgedemo.Domain.MentorshipSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface FeedbackRepository extends JpaRepository<Feedback, UUID> {
    // E3 (DERIVED)
    boolean existsByMentorshipSession(MentorshipSession mentorshipSession);

    // E2 (JPQL): path navigation, newest first
    @Query("SELECT d FROM Feedback d WHERE d.mentorshipSession.student.regNumber = :regNumber ORDER BY d.givenDate DESC")
    List<Feedback> findHistoryByRegNumber(@Param("regNumber") String regNumber);
}
