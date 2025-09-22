package com.faifly.healthsupportsystem.repository;

import com.faifly.healthsupportsystem.domain.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Integer> {

}
