package com.clinic.academicbridgedemo.Repo;

import com.clinic.academicbridgedemo.Domain.MentorshipSession;
import com.clinic.academicbridgedemo.Domain.SessionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface MentorshipSessionRepository extends JpaRepository<MentorshipSession, UUID> {
    // B2 (DERIVED)
    List<MentorshipSession> findByStatusOrderBySessionDateAsc(SessionStatus status);

    // B3 (DERIVED) - Between is inclusive on both ends
    List<MentorshipSession> findBySessionDateBetweenOrderBySessionDateAsc(LocalDate start, LocalDate end);

    // D1 (DERIVED)
    boolean existsByMentorIdAndSessionDateAndStatusNot(UUID mentorId, LocalDate sessionDate, SessionStatus status);

    // Dashboard (DERIVED)
    long countByStatus(SessionStatus status);
    long countBySessionDate(LocalDate sessionDate);

    // F1 (JPQL): one row per status that exists, e.g. ["REQUESTED", 4]
    @Query("SELECT m.status, COUNT(m) FROM MentorshipSession m GROUP BY m.status")
    List<Object[]> countSessionsByStatus();

    // F2 (JPQL UPDATE): one query, no Java loop
    @Modifying
    @Query("UPDATE MentorshipSession m SET m.status = com.clinic.academicbridgedemo.Domain.SessionStatus.DECLINED WHERE m.mentor.id = :mentorId AND m.sessionDate = :date AND m.status <> com.clinic.academicbridgedemo.Domain.SessionStatus.HELD")
    int declineByMentorAndDateExceptHeld(@Param("mentorId") UUID mentorId, @Param("date") LocalDate date);
}
