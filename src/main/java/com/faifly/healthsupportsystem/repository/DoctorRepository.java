package com.faifly.healthsupportsystem.repository;

import com.faifly.healthsupportsystem.domain.entity.Doctor;
import com.faifly.healthsupportsystem.repository.projections.DoctorTotalPatients;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Integer> {

    @Query("""
                SELECT v.doctor.id AS doctorId,
                       COUNT(DISTINCT v.patient.id) AS totalPatients
                FROM Visit v
                WHERE (:doctorIds IS NULL OR v.doctor.id IN :doctorIds)
                GROUP BY v.doctor.id
            """)
    List<DoctorTotalPatients> countTotalPatientsPerDoctor(@Param("doctorIds") List<Integer> doctorIds);

}
