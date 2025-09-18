package com.faifly.healthsupportsystem.repository;

import com.faifly.healthsupportsystem.domain.entity.Visit;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface VisitRepository extends JpaRepository<Visit, Integer> {

    @Query("SELECT COUNT(v) > 0 FROM Visit v " +
            "WHERE v.doctor.id = :doctorId " +
            "AND v.startDateTime < :end " +
            "AND v.endDateTime > :start")
    boolean isVisitSlotTaken(Integer doctorId,
                             LocalDateTime start,
                             LocalDateTime end);

    @EntityGraph(attributePaths = {"patient", "doctor"})
    @Query("""
                SELECT v FROM Visit v
                WHERE v.startDateTime = (
                    SELECT MAX(v2.startDateTime)
                    FROM Visit v2
                    WHERE v2.patient.id = v.patient.id
                      AND v2.doctor.id = v.doctor.id
                      AND (:doctorIds IS NULL OR v2.doctor.id IN :doctorIds)
                )
                AND v.patient.id IN :patientIds
                AND (:doctorIds IS NULL OR v.doctor.id IN :doctorIds)
            """)
    List<Visit> findLastVisitsForPatients(@Param("patientIds") List<Integer> patientIds,
                                          @Param("doctorIds") List<Integer> doctorIds);

}
