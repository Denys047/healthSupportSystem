package com.faifly.healthsupportsystem.repository;

import com.faifly.healthsupportsystem.domain.entity.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PatientRepository extends JpaRepository<Patient, Integer> {

    @Query("""
        SELECT p.id FROM Patient p
        WHERE (:search IS NULL OR LOWER(p.firstName) LIKE LOWER(CONCAT('%', :search, '%')) 
           OR LOWER(p.lastName) LIKE LOWER(CONCAT('%', :search, '%')))
          AND (:doctorIds IS NULL OR EXISTS (
                SELECT 1 FROM Visit v
                WHERE v.patient = p
                  AND v.doctor.id IN :doctorIds
            ))
        """)
    Page<Integer> searchIds(@Param("search") String search,
                            @Param("doctorIds") List<Integer> doctorIds,
                            Pageable pageable);

}
