package com.faifly.healthsupportsystem.repository;

import com.faifly.healthsupportsystem.domain.entity.Visit;
import com.faifly.healthsupportsystem.repository.projections.PatientVisitProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface VisitRepository extends JpaRepository<Visit, Integer> {

    @Query(value = """
            SELECT EXISTS (
                SELECT 1
                FROM visit v
                WHERE v.doctor_id = :doctorId
                  AND v.start_date_time < :end
                  AND v.end_date_time > :start
                UNION ALL
                SELECT 1
                FROM visit v
                WHERE v.patient_id = :patientId
                  AND v.start_date_time < :end
                  AND v.end_date_time > :start
            )
            """, nativeQuery = true)
    Long isVisitSlotTaken(
            @Param("doctorId") Integer doctorId,
            @Param("patientId") Integer patientId,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );

    @Query(value = """
            WITH patient_filter AS (
                SELECT DISTINCT p.id
                FROM patient p
                JOIN visit v ON v.patient_id = p.id
                WHERE (:patientName IS NULL OR MATCH(p.first_name, p.last_name) AGAINST(:patientName IN BOOLEAN MODE))
                  AND (:doctorIds IS NULL OR v.doctor_id IN (:doctorIds))
            ),
            total_count_cte AS (
                SELECT COUNT(*) AS total_count
                FROM patient_filter
            ),
            filtered_patients AS (
                SELECT p.id AS patient_id,
                       p.first_name,
                       p.last_name,
                       tc.total_count
                FROM patient p
                JOIN total_count_cte tc
                ON TRUE
                WHERE p.id IN (SELECT id FROM patient_filter)
                ORDER BY p.id
                LIMIT :size OFFSET :offset
            ),
            last_visits AS (
                SELECT v.id,
                       v.start_date_time,
                       v.end_date_time,
                       v.patient_id,
                       v.doctor_id,
                       ROW_NUMBER() OVER (PARTITION BY v.patient_id, v.doctor_id ORDER BY v.start_date_time DESC) AS rn
                FROM visit v
                WHERE v.patient_id IN (SELECT patient_id FROM filtered_patients)
                  AND (:doctorIds IS NULL OR v.doctor_id IN (:doctorIds))
            ),
            doctor_counts AS (
                SELECT v.doctor_id,
                       COUNT(DISTINCT v.patient_id) AS total_patients
                FROM visit v
                WHERE v.patient_id IN (SELECT patient_id FROM filtered_patients)
                  AND (:doctorIds IS NULL OR v.doctor_id IN (:doctorIds))
                GROUP BY v.doctor_id
            )
            SELECT fp.patient_id,
                   fp.first_name AS patientFirstName,
                   fp.last_name AS patientLastName,
                   fp.total_count,
                   lv.start_date_time AS startDateTime,
                   lv.end_date_time AS endDateTime,
                   d.id AS doctorId,
                   d.first_name AS doctorFirstName,
                   d.last_name AS doctorLastName,
                   dc.total_patients AS totalPatients
            FROM filtered_patients fp
            LEFT JOIN last_visits lv 
                   ON fp.patient_id = lv.patient_id AND lv.rn = 1
            LEFT JOIN doctor d 
                   ON lv.doctor_id = d.id
            LEFT JOIN doctor_counts dc 
                   ON lv.doctor_id = dc.doctor_id
            ORDER BY fp.patient_id;
            """, nativeQuery = true)
    List<PatientVisitProjection> findPatientsWithLastVisitsAndCounts(
            @Param("patientName") String patientName,
            @Param("doctorIds") List<Integer> doctorIds,
            @Param("offset") int offset,
            @Param("size") int size
    );

}
